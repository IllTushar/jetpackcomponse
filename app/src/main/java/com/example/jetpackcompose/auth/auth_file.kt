package com.example.jetpackcompose.auth

import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.WindowInsets
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.safeDrawing
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.windowInsetsPadding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.CardElevation
import androidx.compose.material3.ElevatedCard
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.OutlinedTextFieldDefaults
import androidx.compose.material3.Shapes
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.Font
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.text.input.PasswordVisualTransformation
import androidx.compose.ui.text.input.VisualTransformation
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.jetpackcompose.R
import com.example.otpviewcompose.OtpView


@Composable
fun SignUpScreen(onLogin: (String) -> String) {
    var phoneNumber by rememberSaveable { mutableStateOf("") }
    var showOTP by rememberSaveable { mutableStateOf(false) }
    Column(
        modifier = Modifier
            .fillMaxSize()
            .windowInsetsPadding(WindowInsets.safeDrawing)
    ) {

        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(start = 5.dp, top = 10.dp, end = 5.dp)
        ) {
            Card(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(top = 15.dp, bottom = 15.dp, start = 5.dp),
                elevation = CardDefaults.cardElevation(10.dp),
                colors = CardDefaults.cardColors(containerColor = Color.White),
                shape = RoundedCornerShape(5.dp)
            ) {
                Box(modifier = Modifier.padding(10.dp)) {
                    Text(
                        text = "Artify",
                        fontSize = 18.sp,
                        fontWeight = FontWeight.W500,
                        fontFamily = FontFamily.Serif
                    )
                }
            }
        }

        Box(
            modifier = Modifier
                .fillMaxWidth()
                .weight(1f)
                .padding(start = 10.dp, end = 10.dp),   // takes remaining height
            contentAlignment = Alignment.Center
        ) {

            Card(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(10.dp)
                    .fillMaxSize(0.4f),
                colors = CardDefaults.cardColors(
                    containerColor = Color.White
                ),
                elevation = CardDefaults.cardElevation(
                    defaultElevation = 10.dp
                ),
                shape = RoundedCornerShape(5.dp)
            ) {
                Column(
                    modifier = Modifier
                        .fillMaxSize()
                        .padding(15.dp)
                ) {
                    Text(
                        text = "Login Account",
                        fontSize = 22.sp,
                        fontWeight = FontWeight.W500,
                        fontFamily = FontFamily.Serif,
                        color = TextPrimary
                    )
                    Spacer(modifier = Modifier.height(6.dp))
                    Text(
                        text = "Start converting photos to beautiful art",
                        fontSize = 15.sp,
                        fontWeight = FontWeight.W400,
                        fontFamily = FontFamily.Serif,
                        color = TextSecondary
                    )
                    Spacer(modifier = Modifier.height(28.dp))
                    // Full Name Field
                    if (!showOTP) {
                        ArtifyTextField(
                            label = "Phone Number",
                            value = phoneNumber,
                            onValueChange = { if (phoneNumber.length <= 10) phoneNumber = it },
                            placeholder = "+123456789",
                            keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number),
                            maxLength = 10
                        )
                    } else {
                        submitOTP(phoneNumber)
                    }
                    Spacer(modifier = Modifier.height(20.dp))
                    TextButton(
                        onClick = {
                            showOTP = true
                            onLogin(phoneNumber)
                        },
                        shape = RoundedCornerShape(10.dp),
                        contentPadding = PaddingValues(vertical = 12.dp),
                        colors = ButtonDefaults.textButtonColors(
                            containerColor = ArtifyPink,
                            contentColor = Color.White
                        ),
                        modifier = Modifier.fillMaxWidth()

                    )
                    {
                        Text(
                            text = if (!showOTP) "Login" else "Verify OTP",
                            fontSize = 14.sp,
                            fontWeight = FontWeight.Medium
                        )
                    }
                }
            }
        }
    }
}


@Composable
fun submitOTP(phoneNumber: String) {
    val otpText = rememberSaveable {
        mutableStateOf("")
    }
    OtpView(
        otpText = otpText.value,
        borderFocusedColor = ArtifyPink, //color when focus on a cell
        textColor = TextSecondary, //text color
        modifier = Modifier
            .padding(1.dp)
            .fillMaxWidth()
            .height(60.dp), //modifier for whole view
        otpCount = 4, //size of cells
        textStyle = MaterialTheme.typography.titleLarge //text style
    )
    { it, isFilled ->
        otpText.value = it
    }
}


// Brand Colors
val ArtifyPink = Color(0xFFE91E7A)
val ArtifyPinkLight = Color(0xFFFCE4EF)
val TextPrimary = Color(0xFF1A1A2E)
val TextSecondary = Color(0xFF6B7280)
val InputBorder = Color(0xFFD1D5DB)
val InputBorderFocused = Color(0xFFE91E7A)
val BackgroundColor = Color(0xFFF5F5F7)
val CardBackground = Color(0xFFFFFFFF)

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun ArtifyTextField(
    label: String,
    value: String,
    onValueChange: (String) -> Unit,
    placeholder: String,
    isPassword: Boolean = false,
    passwordVisible: Boolean = false,
    onPasswordVisibilityToggle: (() -> Unit)? = null,
    keyboardOptions: KeyboardOptions = KeyboardOptions.Default,
    maxLength: Int
) {
    val isFocused = remember { mutableStateOf(false) }

    Column {
        Text(
            text = label,
            fontSize = 14.sp,
            fontWeight = FontWeight.Medium,
            color = TextPrimary,
            modifier = Modifier.padding(bottom = 8.dp)
        )

        OutlinedTextField(
            value = value,
            onValueChange = onValueChange,
            modifier = Modifier
                .fillMaxWidth()
                .height(50.dp),
            placeholder = {
                Text(
                    text = placeholder,
                    color = InputBorder,
                    fontSize = 15.sp
                )
            },
            visualTransformation = if (isPassword && !passwordVisible)
                PasswordVisualTransformation()
            else
                VisualTransformation.None,
            trailingIcon = if (isPassword) {
                {
                    IconButton(onClick = { onPasswordVisibilityToggle?.invoke() }) {
                        Icon(
                            painter = painterResource(
                                id = if (passwordVisible)
                                    android.R.drawable.ic_menu_view  // Replace with eye-off icon
                                else
                                    android.R.drawable.ic_menu_view  // Replace with eye icon
                            ),
                            contentDescription = if (passwordVisible) "Hide password" else "Show password",
                            tint = TextSecondary,
                            modifier = Modifier.size(20.dp)
                        )
                    }
                }
            } else null,
            keyboardOptions = keyboardOptions,
            singleLine = true,
            maxLines = maxLength,
            shape = RoundedCornerShape(10.dp),
            colors = OutlinedTextFieldDefaults.colors(
                focusedBorderColor = InputBorderFocused,
                unfocusedBorderColor = InputBorder,
                focusedContainerColor = CardBackground,
                unfocusedContainerColor = CardBackground,
                cursorColor = ArtifyPink,
                focusedTextColor = TextPrimary,
                unfocusedTextColor = TextPrimary
            )
        )
    }
}
