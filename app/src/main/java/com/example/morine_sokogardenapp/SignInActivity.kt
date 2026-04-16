package com.example.morine_sokogardenapp

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.TextView
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import com.loopj.android.http.RequestParams

class SignInActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_sign_in)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

//        code comes here
//         views variables
        val emailEditText : EditText = findViewById(R.id.email)
        val passwordEditText : EditText = findViewById(R.id.password)
        val loginBtn : Button = findViewById(R.id.login_btn)
        val signupTxt : TextView = findViewById(R.id.signup_txt)

//        go to signup intent
        signupTxt.setOnClickListener {
            startActivity(Intent(applicationContext, SignUpActivity::class.java))
        }
//        end of signuptxt
//        handle login
        loginBtn.setOnClickListener {
//            api signin endpoint
            val api ="https://kmuturi.alwaysdata.net/api/signin"

//            create user form data
            val userData = RequestParams()

//            retrieve text i.e email and password from the views
            val email = emailEditText.text.toString()
            val password = passwordEditText.text.toString()

if (email!=""&& password !=""){
    //            add the email and password to user data
    userData.put("email",email)
    userData.put("password",password)

//            send data to the sever - using ApiHelper
    val helper = ApiHelper(applicationContext)
//            cal the log in function
    helper.post_login(api,userData)
}else{
    Toast.makeText(applicationContext,"please fill out the form completely", Toast.LENGTH_SHORT).show()
}
        }
    }
}