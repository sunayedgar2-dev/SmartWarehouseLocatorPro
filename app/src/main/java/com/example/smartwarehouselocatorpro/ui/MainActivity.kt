
package com.example.smartwarehouselocatorpro.ui

import android.os.Bundle
import androidx.activity.viewModels
import androidx.appcompat.app.AppCompatActivity
import androidx.fragment.app.Fragment
import com.example.smartwarehouselocatorpro.R
import com.example.smartwarehouselocatorpro.ui.auth.AuthViewModel
import com.example.smartwarehouselocatorpro.ui.auth.LoginFragment
import com.example.smartwarehouselocatorpro.ui.dashboard.DashboardFragment

class MainActivity : AppCompatActivity() {
    private val authViewModel: AuthViewModel by viewModels()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        authViewModel.authState.observe(this) { isLoggedIn ->
            if (isLoggedIn) {
                replaceFragment(DashboardFragment())
            } else {
                replaceFragment(LoginFragment())
            }
        }
        authViewModel.checkAuthState()
    }

    private fun replaceFragment(fragment: Fragment) {
        supportFragmentManager.beginTransaction()
            .replace(R.id.fragment_container, fragment)
            .commit()
    }
}
