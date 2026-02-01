
package com.example.smartwarehouselocatorpro.ui.auth

import androidx.lifecycle.*
import com.google.android.gms.auth.api.signin.GoogleSignInAccount
import com.google.firebase.auth.FirebaseAuth
import com.google.firebase.auth.GoogleAuthProvider
import kotlinx.coroutines.launch
import kotlinx.coroutines.tasks.await

class AuthViewModel : ViewModel() {
    private val _authState = MutableLiveData<Boolean>()
    val authState: LiveData<Boolean> get() = _authState
    private val auth = FirebaseAuth.getInstance()

    fun checkAuthState() {
        _authState.value = auth.currentUser != null
    }

    fun loginWithEmail(email: String, password: String) {
        viewModelScope.launch {
            try {
                auth.signInWithEmailAndPassword(email, password).await()
                _authState.value = true
            } catch (e: Exception) {
                _authState.value = false
            }
        }
    }

    fun registerWithEmail(email: String, password: String) {
        viewModelScope.launch {
            try {
                auth.createUserWithEmailAndPassword(email, password).await()
                _authState.value = true
            } catch (e: Exception) {
                _authState.value = false
            }
        }
    }

    fun loginWithGoogle(account: GoogleSignInAccount) {
        viewModelScope.launch {
            val credential = GoogleAuthProvider.getCredential(account.idToken, null)
            auth.signInWithCredential(credential).await()
            _authState.value = true
        }
    }

    fun logout() {
        auth.signOut()
        _authState.value = false
    }
}
