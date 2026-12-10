    package com.example.practice6to9

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.unit.dp

private data class Contact(
    val name: String,
    val patronymic: String,
    val surname: String,
    val phone: String,
    val address: String
)

private val lukashin = Contact(
    name = "Евгений",
    patronymic = "Андреевич",
    surname = "Лукашин",
    phone = "+7 495 495 95 95",
    address = "г. Москва, 3-я улица Строителей, д. 25, кв. 12"
)

@Composable
fun Task7Screen() {
    Column(
        modifier = Modifier
            .fillMaxWidth()
            .verticalScroll(rememberScrollState())
            .padding(8.dp),
        verticalArrangement = Arrangement.spacedBy(20.dp)
    ) {
        ContactColumn(lukashin)
        ContactList()
        ContactRow()
    }
}

@Composable
private fun ContactColumn(
    contact: Contact,
    modifier: Modifier = Modifier,
    alignment: Alignment.Horizontal = Alignment.Start
) {
    Column(modifier = modifier, horizontalAlignment = alignment) {
        Text("Имя: ${contact.name}")
        Text("Отчество: ${contact.patronymic}")
        Text("Фамилия: ${contact.surname}")
        Text("Мобильный телефон: ${contact.phone}")
        Text("Адрес: ${contact.address}")
    }
}

@Composable
private fun ContactList() {
    val contacts = listOf(
        lukashin,
        Contact("Василий", "Егорович", "Кузякин", "---", "Ивановская область, дер. Крутово, д. 4"),
        Contact("Людмила", "Прокофьевна", "Калугина", "+7 495 788 78 78", "Москва, Большая Никитская, д. 43, кв. 290")
    )

    Column(verticalArrangement = Arrangement.spacedBy(16.dp)) {
        for (contact in contacts) {
            ContactColumn(
                contact = contact,
                modifier = Modifier.fillMaxWidth().background(Color(0xFFCCCCCC)).padding(8.dp),
                alignment = Alignment.CenterHorizontally
            )
        }
    }
}

@Composable
private fun ContactRow() {
    Row(
        modifier = Modifier.fillMaxWidth().background(Color(0xFFCCCCCC)).padding(8.dp),
        horizontalArrangement = Arrangement.spacedBy(8.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        ContactColumn(
            contact = lukashin,
            modifier = Modifier.weight(1f),
            alignment = Alignment.CenterHorizontally
        )
        Image(
            painter = painterResource(R.drawable.star),
            contentDescription = "Звезда",
            modifier = Modifier.size(24.dp)
        )
    }
}
