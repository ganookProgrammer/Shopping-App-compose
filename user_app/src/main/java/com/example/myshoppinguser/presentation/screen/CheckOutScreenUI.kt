package com.example.myshoppinguser.presentation.screen

import android.R.attr.fontWeight
import android.R.attr.label
import android.R.attr.text
import androidx.compose.foundation.Image
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowBackIosNew
import androidx.compose.material.icons.filled.ArrowDropDown
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Checkbox
import androidx.compose.material3.Divider
import androidx.compose.material3.Icon
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.OutlinedTextFieldDefaults
import androidx.compose.material3.RadioButton
import androidx.compose.material3.Text
import androidx.compose.material3.TextFieldDefaults
import androidx.compose.runtime.Composable
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.focus.focusModifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.myshoppinguser.R
import com.example.myshoppinguser.ui.theme.customBlack
import com.example.myshoppinguser.ui.theme.customPink
import com.example.myshoppinguser.ui.theme.greyBlack

@Preview(showSystemUi = true)
@Composable
fun CheckOutUI(modifier: Modifier = Modifier) {

    val coroutineScope = rememberCoroutineScope()
    val email = remember { mutableStateOf("") }
    val country = remember { mutableStateOf("") }
    val firstName = remember { mutableStateOf("") }
    val lastName = remember { mutableStateOf("") }
    val address = remember { mutableStateOf("") }
    val city = remember { mutableStateOf("") }
    val postCode = remember { mutableStateOf("") }
    val selectedMethod = remember { mutableStateOf("Standard FREE over Rs.4500") }

    Column(
        modifier = Modifier
            .fillMaxWidth()
            .padding(horizontal = 20.dp)
    ) {

        Text(
            "Shipping",
            fontSize = 18.sp,
            fontWeight = FontWeight.SemiBold
        )

        Spacer(modifier = Modifier.height(10.dp))

        Row(verticalAlignment = Alignment.CenterVertically) {
            Icon(
                imageVector = Icons.Filled.ArrowBackIosNew,
                tint = greyBlack,
                contentDescription = null,
                modifier = Modifier.size(10.dp)
            )

            Spacer(modifier = Modifier.width(5.dp))
            Text(
                "Return to cart",
                fontSize = 12.sp,
                color = greyBlack
            )
        }

        Spacer(modifier = Modifier.height(10.dp))
        Row(modifier = Modifier.fillMaxWidth()) {
            Image(
                painterResource(R.drawable.img),
                contentDescription = null,
                modifier = Modifier
                    .width(50.dp)
                    .height(77.dp)
            )

            Spacer(modifier = Modifier.width(10.dp))
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.Absolute.SpaceBetween
            ) {
                Text(
                    text = "One Shoulder Linen Dress ",
                    fontSize = 10.sp,
                    fontWeight = FontWeight.Bold
                )


                Text(
                    "Rs:5700",
                    fontSize = 11.sp,
                    fontWeight = FontWeight.Bold,
                )

            }
        }

        Spacer(modifier = Modifier.height(10.dp))

        Divider(
            modifier = Modifier.fillMaxWidth(),
            thickness = 0.5.dp,
            color = greyBlack

        )

        Spacer(modifier = Modifier.height(5.dp))

        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.Absolute.SpaceBetween
        ) {
            Text(
                text = "Sub Total",
                fontSize = 10.sp,
                color = greyBlack,
                fontWeight = FontWeight.SemiBold
            )

            Text(
                text = "Rs:5740",
                fontSize = 10.sp,
                fontWeight = FontWeight.Bold
            )
        }

        Spacer(modifier = Modifier.height(5.dp))
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.Absolute.SpaceBetween
        ) {
            Text(
                text = "Shipping",
                fontSize = 10.sp,
                color = greyBlack,
                fontWeight = FontWeight.SemiBold
            )

            Text(
                text = "Free",
                fontSize = 10.sp,
                fontWeight = FontWeight.SemiBold,
                color = greyBlack
            )
        }

        Spacer(modifier = Modifier.height(5.dp))

        Divider(
            modifier = Modifier.fillMaxWidth(),
            thickness = 0.5.dp,
            color = greyBlack

        )

        Spacer(modifier = Modifier.height(5.dp))

        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.Absolute.SpaceBetween
        ) {
            Text(
                text = "Total",
                fontSize = 10.sp,
                color = greyBlack,
                fontWeight = FontWeight.SemiBold
            )

            Text(
                text = "Rs:5740",
                fontSize = 10.sp,
                fontWeight = FontWeight.Bold
            )
        }

        Spacer(modifier = Modifier.height(8.dp))
        Divider(
            modifier = Modifier.fillMaxWidth(),
            thickness = 0.5.dp,
            color = Color.Black

        )

        Spacer(modifier = Modifier.height(10.dp))
        Row(
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.SpaceBetween,
            modifier = Modifier.fillMaxWidth()
        ) {
            Text(
                text = "Contact Information",
                fontSize = 12.sp,
                fontWeight = FontWeight.Bold,
                color = greyBlack
            )

            Row() {
                Text(
                    text = "Already have an account? ",
                    fontSize = 10.sp,
                    color = greyBlack
                )

                Text(
                    text = "Login",
                    fontSize = 10.sp,
                    color = greyBlack
                )
            }

        }

        Spacer(modifier = Modifier.height(15.dp))

        OutlinedTextField(
            value = "",
            onValueChange = {},
            label = { Text(text = "Email") },
            modifier = Modifier.fillMaxWidth(),
            shape = RoundedCornerShape(8.dp),
            colors = OutlinedTextFieldDefaults.colors(
                focusedBorderColor = customPink,
                unfocusedBorderColor = customPink
            )
        )

        Spacer(modifier = Modifier.height(15.dp))

        Text(
            text = "Shipping Address",
            fontSize = 12.sp,
            fontWeight = FontWeight.Bold,
            color = greyBlack
        )


        Spacer(modifier = Modifier.height(10.dp))

        // Select Country / region
        OutlinedTextField(
            value = "",
            onValueChange = {},
            label = { Text(text = "Country / Region") },
            modifier = Modifier.fillMaxWidth(),
            shape = RoundedCornerShape(8.dp),
            colors = OutlinedTextFieldDefaults.colors(
                focusedBorderColor = customPink,
                unfocusedBorderColor = customPink
            ),
            trailingIcon = {
                Icon(
                    Icons.Filled.ArrowDropDown,
                    contentDescription = null
                )
            }
        )
        Spacer(modifier = Modifier.height(10.dp))

        //city postal code
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.spacedBy(10.dp)
        ) {
            OutlinedTextField(
                value = "",
                onValueChange = {},
                shape = RoundedCornerShape(8.dp),
                colors = OutlinedTextFieldDefaults.colors(
                    focusedBorderColor = customPink,
                    unfocusedBorderColor = customPink
                ),
                modifier = Modifier
                    .fillMaxWidth()
                    .weight(1f),
                label = { Text(text = "City") }
            )

            OutlinedTextField(
                value = "",
                onValueChange = {},
                shape = RoundedCornerShape(8.dp),
                colors = OutlinedTextFieldDefaults.colors(
                    focusedBorderColor = customPink,
                    unfocusedBorderColor = customPink
                ),
                modifier = Modifier
                    .fillMaxWidth()
                    .weight(1f),
                label = { Text(text = "Postal code") }
            )
        }

        Spacer(modifier = Modifier.height(10.dp))
        OutlinedTextField(
            value = "",
            onValueChange = {},
            modifier = Modifier.fillMaxWidth(),
            colors = OutlinedTextFieldDefaults.colors(
                focusedBorderColor = customPink,
                unfocusedBorderColor = customPink
            ),
            shape = RoundedCornerShape(8.dp),
            label = { Text(text = "Contact number") }
        )

        //check box save information for next time
        Spacer(modifier = Modifier.height(10.dp))
        Row(verticalAlignment = Alignment.CenterVertically) {
            Checkbox(
                checked = true,
                onCheckedChange = {}
            )

            Text(text = "Save this information for next time")
        }

        // shipping Method

        Spacer(modifier = Modifier.height(10.dp))
        Text(
            text = "Shipping Method",
            fontSize = 12.sp,
            fontWeight = FontWeight.Bold,
            color = greyBlack
        )
        Spacer(modifier = Modifier.height(15.dp))
        Box(
            modifier = Modifier
                .fillMaxWidth()
                .border(1.dp, customPink, RoundedCornerShape(8.dp))
                .padding(horizontal = 5.dp)
        ) {

            Column {
                Row(verticalAlignment = Alignment.CenterVertically) {
                    RadioButton(
                        selected = false,
                        onClick = {}
                    )
                    Text(
                        text = "Standard FREE delivery over Rs:4500",
                        fontSize = 12.sp,
                        modifier = Modifier.fillMaxWidth()
                            .weight(1f)
                    )
                    Text(text = "Free",
                        fontSize = 10.sp,
                        fontWeight = FontWeight.Bold,
                        modifier = Modifier.fillMaxWidth()
                            .weight(0.15f))
                }


                Divider(
                    modifier = Modifier.fillMaxWidth(),
                    thickness = 1.dp,
                    color = customBlack
                )

                Row(verticalAlignment = Alignment.CenterVertically) {
                    RadioButton(
                        selected = false,
                        onClick = {}
                    )
                    Text(
                        text = "Cash on delivery over Rs:4500 (Free Delivery, COD processing fee only)",
                        fontSize = 12.sp,
                        modifier = Modifier.fillMaxWidth()
                            .weight(1f)
                    )
                    Text(text = "100",
                        fontSize = 10.sp,
                        textAlign = TextAlign.Center,
                        fontWeight = FontWeight.Bold,
                        modifier = Modifier.fillMaxWidth()
                            .weight(0.2f))
                }
            }
        }
        Spacer(modifier = Modifier.height(20.dp))
        OutlinedButton(
            onClick = {},
            modifier = Modifier.fillMaxWidth(),
            shape = RoundedCornerShape(8.dp),
            colors = ButtonDefaults.buttonColors(
                containerColor = Color.DarkGray
            )
        ) {Text(text = "Continue to Shipping") }


    }
}