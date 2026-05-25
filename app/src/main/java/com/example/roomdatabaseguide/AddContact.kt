package com.example.roomdatabaseguide



import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.Button
import androidx.compose.material3.Text
import androidx.compose.material3.TextField
import androidx.compose.runtime.Composable
import androidx.compose.ui.unit.dp


@Composable
fun AddContactDialog(
   state: ContactState,
   onEvent:(ContactEvent)-> Unit
){
    AlertDialog(
        onDismissRequest = {
            onEvent(ContactEvent.HideDialog)
        },
        title ={
            Text(
                text = "Add Contact"
            )
        },
        text = {
            Column(
                verticalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                TextField(
                    value = state.FirstName,
                    onValueChange = {
                        onEvent(ContactEvent.SetFirstName(it))
                    },
                    placeholder = {
                        Text(
                            text = "First Name"
                        )
                    }
                )
                TextField(
                    value = state.LastName,
                    onValueChange = {
                        onEvent(ContactEvent.SetLastName(it))
                    },
                    placeholder = {
                        Text(
                            text = "Last Name"
                        )
                    }
                )
                TextField(
                    value = state.PhoneNumber,
                    onValueChange = {
                        onEvent(ContactEvent.SetPhoneNumber(it))
                    },
                    placeholder = {
                        Text(
                            text = "Phone Name"
                        )
                    }
                )
            }
        },
        dismissButton = {
            Button(
                onClick = {
                    onEvent(ContactEvent.HideDialog)
                }
            ) {
                Text(
                    text = "Dismiss"
                )
            }
        },
        confirmButton = {
            Button(
                onClick = {
                    onEvent(ContactEvent.SaveContact)
                }
            ) {
                Text(
                    text = "Confirm"
                )
            }
        }
    )
}


