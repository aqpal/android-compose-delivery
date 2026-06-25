package com.example.reviewforandroidapp.ui.screens

import androidx.compose.animation.Crossfade
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.reviewforandroidapp.R
import com.example.reviewforandroidapp.data.model.AuthMode
import com.example.reviewforandroidapp.data.model.AuthStep
import com.example.reviewforandroidapp.ui.theme.AppDarkText
import com.example.reviewforandroidapp.ui.theme.AppEmerald
import com.example.reviewforandroidapp.ui.theme.AppLightGray

@Composable
fun AuthenticationMainScreen(
    onAuthSuccess: (userId: String, name: String) -> Unit
) {
    var currentStep by remember { mutableStateOf(AuthStep.INPUT_FORM) }
    var authMode by remember { mutableStateOf(AuthMode.SIGN_UP) }

    var phoneNumber by remember { mutableStateOf("") }
    var fullName by remember { mutableStateOf("") }
    var otpCode by remember { mutableStateOf("") }

    Scaffold(
        containerColor = AppLightGray
    ) { paddingValues ->
        Box(
            modifier = Modifier
                .fillMaxSize()
                .padding(paddingValues)
                .padding(24.dp),
            contentAlignment = Alignment.Center
        ) {
            Crossfade(targetState = currentStep, label = "AuthTransitions") { step ->
                when (step) {
                    AuthStep.INPUT_FORM -> {
                        AuthInputForm(
                            authMode = authMode,
                            onModeChange = { authMode = it },
                            phoneNumber = phoneNumber,
                            onPhoneChange = { phoneNumber = it },
                            fullName = fullName,
                            onNameChange = { fullName = it },
                            onNextClick = { currentStep = AuthStep.VERIFY_OTP }
                        )
                    }
                    AuthStep.VERIFY_OTP -> {
                        VerifyOtpStep(
                            otpCode = otpCode,
                            onOtpChange = { otpCode = it },
                            onVerifyClick = {
                                val finalName = if (authMode == AuthMode.SIGN_UP) fullName else "User"
                                onAuthSuccess("user_id_12345", finalName)
                            },
                            onBackClick = { currentStep = AuthStep.INPUT_FORM }
                        )
                    }
                }
            }
        }
    }
}

@Composable
fun AuthInputForm(
    authMode: AuthMode,
    onModeChange: (AuthMode) -> Unit,
    phoneNumber: String,
    onPhoneChange: (String) -> Unit,
    fullName: String,
    onNameChange: (String) -> Unit,
    onNextClick: () -> Unit
) {
    Column(
        modifier = Modifier.fillMaxWidth(),
        horizontalAlignment = Alignment.Start,
        verticalArrangement = Arrangement.spacedBy(16.dp)
    ) {
        Text(
            text = if (authMode == AuthMode.SIGN_UP) stringResource(R.string.auth_signup) else stringResource(R.string.auth_login),
            fontSize = 24.sp,
            fontWeight = FontWeight.Bold,
            color = AppDarkText
        )

        Text(
            text = stringResource(R.string.auth_welcome_msg),
            fontSize = 14.sp,
            color = Color.Gray
        )

        Row(
            modifier = Modifier
                .fillMaxWidth()
                .background(Color(0xFFE9ECEF), RoundedCornerShape(8.dp))
                .padding(4.dp)
        ) {
            Button(
                onClick = { onModeChange(AuthMode.SIGN_UP) },
                colors = ButtonDefaults.buttonColors(
                    containerColor = if (authMode == AuthMode.SIGN_UP) Color.White else Color.Transparent,
                    contentColor = if (authMode == AuthMode.SIGN_UP) AppEmerald else Color.Gray
                ),
                elevation = if (authMode == AuthMode.SIGN_UP) ButtonDefaults.buttonElevation(defaultElevation = 2.dp) else null,
                shape = RoundedCornerShape(6.dp),
                modifier = Modifier.weight(1f)
            ) {
                Text(stringResource(R.string.auth_signup), fontWeight = FontWeight.Bold)
            }

            Button(
                onClick = { onModeChange(AuthMode.LOGIN) },
                colors = ButtonDefaults.buttonColors(
                    containerColor = if (authMode == AuthMode.LOGIN) Color.White else Color.Transparent,
                    contentColor = if (authMode == AuthMode.LOGIN) AppEmerald else Color.Gray
                ),
                elevation = if (authMode == AuthMode.LOGIN) ButtonDefaults.buttonElevation(defaultElevation = 2.dp) else null,
                shape = RoundedCornerShape(6.dp),
                modifier = Modifier.weight(1f)
            ) {
                Text(stringResource(R.string.auth_login), fontWeight = FontWeight.Bold)
            }
        }

        Spacer(modifier = Modifier.height(8.dp))

        if (authMode == AuthMode.SIGN_UP) {
            OutlinedTextField(
                value = fullName,
                onValueChange = onNameChange,
                label = { Text(stringResource(R.string.full_name_label)) },
                placeholder = { Text(stringResource(R.string.full_name_hint)) },
                singleLine = true,
                shape = RoundedCornerShape(12.dp),
                modifier = Modifier.fillMaxWidth(),
                colors = OutlinedTextFieldDefaults.colors(focusedBorderColor = AppEmerald, focusedLabelColor = AppEmerald)
            )
        }

        OutlinedTextField(
            value = phoneNumber,
            onValueChange = onPhoneChange,
            label = { Text(stringResource(R.string.phone_label)) },
            placeholder = { Text(stringResource(R.string.phone_hint)) },
            keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Phone),
            singleLine = true,
            shape = RoundedCornerShape(12.dp),
            modifier = Modifier.fillMaxWidth(),
            colors = OutlinedTextFieldDefaults.colors(focusedBorderColor = AppEmerald, focusedLabelColor = AppEmerald)
        )

        val isButtonEnabled = if (authMode == AuthMode.SIGN_UP) {
            fullName.trim().split(" ").size >= 2 && phoneNumber.length >= 9
        } else {
            phoneNumber.length >= 9
        }

        Button(
            onClick = onNextClick,
            enabled = isButtonEnabled,
            colors = ButtonDefaults.buttonColors(containerColor = AppEmerald),
            shape = RoundedCornerShape(12.dp),
            modifier = Modifier
                .fillMaxWidth()
                .height(52.dp)
        ) {
            Text(text = stringResource(R.string.next_btn), fontSize = 16.sp, fontWeight = FontWeight.Bold)
        }
    }
}

@Composable
fun VerifyOtpStep(
    otpCode: String,
    onOtpChange: (String) -> Unit,
    onVerifyClick: () -> Unit,
    onBackClick: () -> Unit
) {
    Column(
        modifier = Modifier.fillMaxWidth(),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.spacedBy(16.dp)
    ) {
        Text(text = stringResource(R.string.otp_verify_title), fontSize = 24.sp, fontWeight = FontWeight.Bold, color = AppDarkText)
        Text(text = stringResource(R.string.otp_verify_msg), fontSize = 14.sp, color = Color.Gray)

        Spacer(modifier = Modifier.height(16.dp))

        OutlinedTextField(
            value = otpCode,
            onValueChange = onOtpChange,
            label = { Text(stringResource(R.string.otp_label)) },
            placeholder = { Text(stringResource(R.string.otp_hint)) },
            keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number),
            singleLine = true,
            textStyle = MaterialTheme.typography.bodyLarge.copy(textAlign = TextAlign.Center, letterSpacing = 8.sp),
            shape = RoundedCornerShape(12.dp),
            modifier = Modifier.fillMaxWidth(),
            colors = OutlinedTextFieldDefaults.colors(focusedBorderColor = AppEmerald, focusedLabelColor = AppEmerald)
        )

        Button(
            onClick = onVerifyClick,
            enabled = otpCode.length >= 4,
            colors = ButtonDefaults.buttonColors(containerColor = AppEmerald),
            shape = RoundedCornerShape(12.dp),
            modifier = Modifier
                .fillMaxWidth()
                .height(52.dp)
        ) {
            Text(text = stringResource(R.string.otp_confirm_btn), fontSize = 16.sp, fontWeight = FontWeight.Bold)
        }

        TextButton(onClick = onBackClick) {
            Text(text = stringResource(R.string.back_to_edit), color = Color.Gray)
        }
    }
}
