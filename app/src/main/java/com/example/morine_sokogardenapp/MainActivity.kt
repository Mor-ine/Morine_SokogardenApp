package com.example.morine_sokogardenapp

import android.app.Application
import android.content.Intent
import android.os.Bundle
import android.view.View
import android.widget.Button
import android.widget.ProgressBar
import android.widget.TextView
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import androidx.recyclerview.widget.RecyclerView
import com.google.android.gms.ads.AdRequest
import com.google.android.gms.ads.AdView
import com.google.android.gms.ads.MobileAds

class MainActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_main)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

//        Code comes here
        MobileAds.initialize(applicationContext)

        val adView: AdView = findViewById(R.id.adview)
        val adRequest = AdRequest.Builder().build()

        adView.loadAd(adRequest)

//        signup btn
        val signUpBtn: Button = findViewById(R.id.signup)
        signUpBtn.setOnClickListener {
            val intent = Intent(applicationContext, SignUpActivity::class.java)
            startActivity(intent)
        }
//        end of signup btn


//        signin btn
        val SignInBtn : Button = findViewById(R.id.signin)
        SignInBtn.setOnClickListener {
            val intent = Intent(applicationContext, SignInActivity::class.java)
            startActivity(intent)

//            end of sign in
        }

//            contact us
            val ContactusBtn : Button = findViewById(R.id.contact)
            ContactusBtn.setOnClickListener {
                val intent = Intent(applicationContext, ContactUsActivity::class.java)
                startActivity(intent)
            }
//                end of contact us
//                about us
                val AboutUsBtn : Button = findViewById(R.id.about)
                AboutUsBtn.setOnClickListener {
                    val  intent = Intent (applicationContext, AboutUsActivity::class.java)
                    startActivity(intent)
                }
//        end of about us btn
        val  prefs = getSharedPreferences("user_session",MODE_PRIVATE)
        val username = prefs.getString("username","")

        val usernameTXt : TextView=findViewById(R.id.username_txt)
       val logoutBtn : Button = findViewById(R.id.logout)
        logoutBtn.setOnClickListener {
            getSharedPreferences("user_session",MODE_PRIVATE).edit().clear().apply()
            recreate()
        }


        if (username !=""){
            usernameTXt.text = "Welcome $username"
            SignInBtn.visibility = View.GONE
            signUpBtn.visibility = View.GONE
        }else{
            usernameTXt.visibility = View.GONE
            SignInBtn.visibility = View.VISIBLE
            signUpBtn.visibility = View.VISIBLE
        }

//        find views
        val progressBar : ProgressBar = findViewById(R.id.progress_bar)
        val  recyclerView : RecyclerView = findViewById(R.id.recycler_view)

//        api endpoint for get products
        val api = "https://kmuturi.alwaysdata.net/api/get_products"

//        use helper to fetch the products from api
        val helper = ApiHelper(applicationContext)
        helper.loadProducts(api,recyclerView,progressBar)

            }

            }

