package com.example.roomdatabaseguide

import java.util.Collections.emptyList

data class ContactState(
    val Contacts : List<Contact> = emptyList(),
    val FirstName : String = "",
    val LastName : String = "",
    val PhoneNumber : String = "",
    val isAddingContact: Boolean = false,
    val sortType: SortType = SortType.FIRST_NAME
)
