package com.example.loginpractice

import android.app.Activity
import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.TextView

class MainActivity : Activity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        val username = findViewById<EditText>(R.id.etUsername)
        val password = findViewById<EditText>(R.id.etPassword)
        val loginButton = findViewById<Button>(R.id.btnLogin)
        val message = findViewById<TextView>(R.id.tvMessage)

        loginButton.setOnClickListener {
            when (LoginValidator.validate(
                username.text.toString().trim(),
                password.text.toString()
            )) {
                LoginResult.SUCCESS ->
                    message.text = "Đăng nhập thành công!10"
                LoginResult.EMPTY_USERNAME ->
                    message.text = "Vui lòng nhập tên đăng nhập."
                LoginResult.EMPTY_PASSWORD ->
                    message.text = "Vui lòng nhập mật khẩu."
                LoginResult.INVALID_CREDENTIALS ->
                    message.text = "Tên đăng nhập hoặc mật khẩu không đúng."
            }
        }
    }
}
