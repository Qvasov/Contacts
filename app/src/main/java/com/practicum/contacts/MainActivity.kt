package com.practicum.contacts

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.sizeIn
import androidx.compose.material3.Icon
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.practicum.contacts.ui.theme.ContactsTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            ContactsTheme {
                ContactDetails(
                    contact = Contact(
                        name = "Евгений",
                        surname = "Андреевич",
                        familyName = "Лукашин",
                        phone = "+7 495 495 95 95",
                        isFavorite = true,
                        address = "г. Москва, 3-я улица Строителей, д. 25, кв. 12",
                        email = "ELukashin@practicum.ru"
                    )
                )
            }
        }
    }
}

@Composable
fun ContactDetails(contact: Contact) {
    Column(
        modifier = Modifier
            .fillMaxWidth()
            .padding(top = 40.dp, bottom = 10.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        contact.imageRes?.let {
            Image(
                painter = painterResource(id = contact.imageRes),
                contentDescription = null,
                contentScale = ContentScale.Fit,
                modifier = Modifier
                    .sizeIn(maxHeight = 50.dp, maxWidth = 50.dp)
                    .background(Color.LightGray)
            )
        } ?: Box {
            Icon(
                tint = Color.LightGray,
                painter = painterResource(id = R.drawable.circle),
                contentDescription = null,
                modifier = Modifier
                    .align(Alignment.Center)
                    .padding(vertical = 10.dp)
            )
            Text(
                text = contact.name.take(1) + contact.familyName.take(1),
                modifier = Modifier.align(Alignment.Center),
                fontSize = 14.sp,
                fontWeight = FontWeight(500)
            )
        }

        Row {
            Text(
                contact.name + (contact.surname?.let { " ${contact.surname}" } ?: ""),
                fontSize = 14.sp,
                fontWeight = FontWeight(600)
            )
        }
        Row(
            verticalAlignment = Alignment.Bottom,
            horizontalArrangement = Arrangement.Center,
            modifier = Modifier.padding(bottom = 30.dp)
        ) {
            Text(
                text = contact.familyName,
                fontWeight = FontWeight(500),
                fontSize = 16.sp,
            )
            if (contact.isFavorite) Image(
                modifier = Modifier
                    .size(20.dp)
                    .padding(start = 5.dp),
                painter = painterResource(id = android.R.drawable.star_big_on),
                contentDescription = null
            )

        }

        InfoRow(stringResource(id = R.string.phone), contact.phone.ifEmpty { "-" })
        InfoRow(stringResource(id = R.string.address), contact.address)
        contact.email?.let { InfoRow(stringResource(id = R.string.email), contact.email) }
    }
}

@Composable
fun InfoRow(title: String, value: String) {
    Row(
        verticalAlignment = Alignment.CenterVertically,
        modifier = Modifier.padding(7.dp)
    ) {
        Text(
            text = "$title:",
            modifier = Modifier
                .weight(0.5f)
                .padding(start = 24.dp, end = 5.dp),
            textAlign = TextAlign.End,
            fontSize = 12.sp,
            fontStyle = FontStyle.Italic

        )
        Text(
            text = value,
            modifier = Modifier
                .weight(0.5f)
                .padding(start = 5.dp, end = 24.dp),
            textAlign = TextAlign.Start,
            fontSize = 12.sp
        )
    }

}

@Preview(
    showSystemUi = true,
)
@Composable
fun ContactColumnPreview() {
    ContactDetails(
        contact = Contact(
            name = "Евгений",
            surname = "Андреевич",
            familyName = "Лукашин",
            phone = "+7 495 495 95 95",
            isFavorite = true,
            address = "г. Москва, 3-я улица Строителей, д. 25, кв. 12",
            email = "ELukashin@practicum.ru"
        )
    )
}

@Preview(
    showSystemUi = true,
)
@Composable
fun ContactColumnPreview2() {
    ContactDetails(
        contact = Contact(
            name = "Василий",
            familyName = "Кузякин",
            imageRes = R.drawable.img,
            phone = "",
            address = "Ивановская область, дер. Крутово, д. 4"
        )
    )
}