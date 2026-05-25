package com.example.roomdatabaseguide

sealed interface ContactEvent {
    object SaveContact : ContactEvent
    data class SetFirstName(val FirstName : String) : ContactEvent
    data class SetLastName(val LastName: String) : ContactEvent
    data class SetPhoneNumber(val PhoneNumber : String): ContactEvent
    object ShowDialog : ContactEvent
    object HideDialog : ContactEvent
    data class SortContact(val sortType: SortType): ContactEvent
    data class DeleteContact(val contact: Contact): ContactEvent

}