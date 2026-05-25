package com.example.roomdatabaseguide

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import kotlinx.coroutines.ExperimentalCoroutinesApi
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.combine
import kotlinx.coroutines.flow.flatMapLatest
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch

class ContactViewModel(
    private val deo:ContactDao
): ViewModel(){

    private val _SortType = MutableStateFlow(SortType.FIRST_NAME)
    @OptIn(ExperimentalCoroutinesApi::class)
    private val _Contacts = _SortType
        .flatMapLatest {  sortType ->
            when(sortType) {
                SortType.FIRST_NAME -> deo.getContactOrderedByFirstName()
                SortType.LAST_NAME -> deo.getContactOrderByLastName()
                SortType.PHONE_NUMBER -> deo.getContactOrderByPhoneNumber()
            }
        }
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(),emptyList())
    private val _State = MutableStateFlow(ContactState())
    val state = combine(_State,_SortType,_Contacts) { state,sortType,contacts ->
        state.copy(
            sortType = sortType,
            Contacts = contacts
        )
    }.stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), ContactState())
    fun OnEvent(Event: ContactEvent){
        when(Event){
            is ContactEvent.DeleteContact -> {
                viewModelScope.launch {
                    deo.deleteContact(Event.contact)
                }
            }
            is ContactEvent.HideDialog -> {
                _State.update { it.copy(
                    isAddingContact = false,
                    FirstName = "",
                    LastName = "",
                    PhoneNumber = ""
                ) }
            }
            is ContactEvent.SaveContact -> {
                val FirstName = state.value.FirstName
                val LastName = state.value.LastName
                val PhoneNumber = state.value.PhoneNumber

                if (FirstName.isBlank() || LastName.isBlank() || PhoneNumber.isBlank()){
                    return
                }
                val contact = Contact(
                    firstName = FirstName,
                    lastName = LastName,
                    phoneNumber = PhoneNumber,
                )
                viewModelScope.launch {
                    deo.upsertContact(contact)
                }
                _State.update { it.copy(
                    isAddingContact = false,
                    FirstName = "",
                    LastName = "",
                    PhoneNumber = ""
                )
                }
            }
            is ContactEvent.SetFirstName -> {
                _State.update { it.copy(
                    FirstName = Event.FirstName
                ) }
            }
            is ContactEvent.SetLastName ->{
                _State.update { it.copy(
                    LastName = Event.LastName
                ) }
            }
            is ContactEvent.SetPhoneNumber -> {
                _State.update { it.copy(
                    PhoneNumber = Event.PhoneNumber
                ) }
            }
            is ContactEvent.ShowDialog ->{
                _State.update { it.copy(
                    isAddingContact = true
                ) }
            }
            is ContactEvent.SortContact -> {
                _SortType.value = Event.sortType
            }
        }
    }
}