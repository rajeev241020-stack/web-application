package com.orufy.browser

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.*
import androidx.compose.material3.Button
import androidx.compose.material3.Text
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.credentials.CredentialManager
import androidx.credentials.GetCredentialRequest
import androidx.lifecycle.viewmodel.compose.viewModel
import com.google.android.gms.auth.api.Auth
import com.orufy.browser.ui.theme.WebBrowserApplicationTheme

import kotlinx.coroutines.launch
import com.google.android.libraries.identity.googleid.GetGoogleIdOption
import com.google.firebase.auth.FirebaseAuth
import com.google.firebase.auth.GoogleAuthProvider
import com.orufy.browser.Repository.HistoryRepository
import com.orufy.browser.RoomDatabase.AppDatabase
import com.orufy.browser.ui.theme.WebBrowserApplicationTheme
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch
import com.google.android.libraries.identity.googleid.GoogleIdTokenCredential
import com.google.firebase.Firebase
import com.google.firebase.auth.FirebaseUser
import com.google.firebase.auth.auth


class MainActivity : ComponentActivity() {

    private lateinit var auth: FirebaseAuth
    private lateinit var credentialManager: CredentialManager

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()

        auth = FirebaseAuth.getInstance()
        credentialManager = CredentialManager.create(this)

        setContent {
            WebBrowserApplicationTheme {

                val context = LocalContext.current
                val database = remember { AppDatabase.DatabaseProvider.getDatabase(context) }
                val repository = remember { HistoryRepository(database.historyDao()) }
                val historyViewModel: HistoryViewModel = viewModel(
                    factory = HistoryViewModel.Factory(repository)
                )

                var currentScreen by remember { mutableStateOf("signin") }
                var openedUrl by remember { mutableStateOf("") }
                AutoSignInCheck {
                    currentScreen = "home"
                }

                when (currentScreen) {

                    "signin" -> {
                        SignInScreen(
                            onLogin = {
                                signInWithGoogle(
                                    onSuccess = {
                                        currentScreen = "home"
                                    }
                                )
                            }
                        )
                    }

                    "home" -> {
                        HomeScreen(
                            viewModel = historyViewModel,
                            onOpenUrl = { url ->
                                openedUrl = url
                                currentScreen = "webview"

                                historyViewModel.addUrl(url)
                            },
                            onLogout = {
                                auth.signOut()
                                currentScreen = "signin"
                            },
                            onHistory = {
                                currentScreen = "history"
                            }
                        )
                    }

                    "history" -> {
                        HistoryScreen(
                            viewModel = historyViewModel,
                            onClose = {
                                currentScreen = "home"
                            },
                            onOpenUrl = { url ->
                                openedUrl = url
                                currentScreen = "webview"
                            }
                        )
                    }

                    "webview" -> {
                        WebViewScreen(
                            url = openedUrl,
                            onClose = {
                                currentScreen = "home"
                            }
                        )
                    }
                }
            }
        }
    }

    private fun signInWithGoogle(onSuccess: () -> Unit) {

        val googleIdOption = GetGoogleIdOption.Builder()
            .setServerClientId(getString(R.string.web_clint))
            .setFilterByAuthorizedAccounts(true)
            .setAutoSelectEnabled(true)
            .build()

        val request = GetCredentialRequest.Builder()
            .addCredentialOption(googleIdOption)
            .build()

        CoroutineScope(Dispatchers.Main).launch {

            try {

                val result = credentialManager.getCredential(
                    request = request,
                    context = this@MainActivity
                )

                val credential = result.credential

                val googleIdTokenCredential =
                    GoogleIdTokenCredential.createFrom(credential.data)

                val firebaseCredential =
                    GoogleAuthProvider.getCredential(
                        googleIdTokenCredential.idToken,
                        null
                    )

                auth.signInWithCredential(firebaseCredential)
                    .addOnSuccessListener {
                        onSuccess()
                    }

            } catch (e: Exception) {
                e.printStackTrace()
            }
        }
    }
}

@Composable
fun SignInScreen(
    onLogin: () -> Unit,
    modifier: Modifier = Modifier
) {
    Column(
        modifier = modifier
            .fillMaxSize()
            .padding(24.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ) {
        Text(
            text = "Web Browser App",
            fontSize = 28.sp,
            fontWeight = FontWeight.Bold
        )
        Spacer(modifier = Modifier.height(24.dp))
        Button(onClick = onLogin) {
            Text("Continue with Google")
        }
    }
}
@Composable
fun AutoSignInCheck(onSuccess: () -> Unit) {

    val currentUser = Firebase.auth.currentUser

    LaunchedEffect(currentUser) {
        if (currentUser != null) {
            onSuccess()
        }
    }
}

@Preview(showBackground = true)
@Composable
fun SignInPreview() {
    WebBrowserApplicationTheme {
        SignInScreen(onLogin = {})
    }

}
