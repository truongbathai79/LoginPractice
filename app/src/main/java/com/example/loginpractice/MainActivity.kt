package com.example.loginpractice

import android.app.Activity
import android.graphics.Color
import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.TextView

class MainActivity : Activity() {

    private val validator = LoginValidator()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        val usernameInput = findViewById<EditText>(R.id.edtUsername)
        val passwordInput = findViewById<EditText>(R.id.edtPassword)
        val loginButton = findViewById<Button>(R.id.btnLogin)
        val resultText = findViewById<TextView>(R.id.txtResult)

        loginButton.setOnClickListener {
            val result = validator.validate(
                username = usernameInput.text.toString().trim(),
                password = passwordInput.text.toString()
            )

            resultText.text = when (result) {
                LoginResult.EmptyUsername -> "Vui lòng nhập tên đăng nhập"
                LoginResult.EmptyPassword -> "Vui lòng nhập mật khẩu"
                LoginResult.Success -> "Đăng nhập thành công"
                LoginResult.InvalidCredentials ->
                    "Tên đăng nhập hoặc mật khẩu không đúng"
            }

            resultText.setTextColor(
                if (result == LoginResult.Success) Color.rgb(22, 130, 70)
                else Color.rgb(190, 35, 45)
            )
        }
    }
}
