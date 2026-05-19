package com.arcittakinanthi.mobpro1.screen

import android.widget.Toast
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.filled.Check
import androidx.compose.material.icons.filled.MoreVert
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.Button
import androidx.compose.material3.DropdownMenu
import androidx.compose.material3.DropdownMenuItem
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.RadioButton
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.material3.TopAppBar
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.unit.dp
import com.arcittakinanthi.mobpro1.R
import com.arcittakinanthi.mobpro1.database.TransaksiViewModel

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun EditScreen(
    transaksiId: Int,
    onBackClick: () -> Unit,
    viewModel: TransaksiViewModel
) {
    val context = LocalContext.current
    val listTransaksi by viewModel.allTransaksi.collectAsState(initial = emptyList())
    val transaksiDetail = listTransaksi.find { it.id == transaksiId }

    var nama by remember { mutableStateOf("") }
    var nominal by remember { mutableStateOf("") }
    var kategori by remember { mutableStateOf("") }
    var expanded by remember { mutableStateOf(false) }
    var openDialog by remember { mutableStateOf(false) }

    LaunchedEffect(transaksiDetail) {
        transaksiDetail?.let {
            nama = it.nama
            nominal = it.nominal
            kategori = it.kategori
        }
    }

    val options = listOf(
        stringResource(R.string.kat_makanan),
        stringResource(R.string.kat_transport),
        stringResource(R.string.kat_lainnya)
    )

    if (openDialog) {
        AlertDialog(
            onDismissRequest = { openDialog = false },
            title = {
                Text(text = stringResource(R.string.konfirmasi))
            },
            text = {
                Text(text = stringResource(R.string.pesan_hapus))
            },
            confirmButton = {
                Button(
                    onClick = {
                        transaksiDetail?.let {
                            viewModel.delete(it)
                            Toast.makeText(
                                context,
                                "Data berhasil dihapus!",
                                Toast.LENGTH_SHORT
                            ).show()
                            openDialog = false
                            onBackClick()
                        }
                    }
                ) {
                    Text(text = stringResource(R.string.ya))
                }
            },
            dismissButton = {
                TextButton(
                    onClick = { openDialog = false }
                ) {
                    Text(text = stringResource(R.string.batal))
                }
            }
        )
    }

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text(stringResource(R.string.edit_data)) },
                navigationIcon = {
                    IconButton(onClick = onBackClick) {
                        Icon(
                            imageVector = Icons.AutoMirrored.Filled.ArrowBack,
                            contentDescription = "Back"
                        )
                    }
                },
                actions = {
                    IconButton(
                        onClick = {
                            if (nama.isNotEmpty() && nominal.isNotEmpty() && kategori.isNotEmpty()) {
                                viewModel.update(transaksiId, nama, nominal, kategori)
                                Toast.makeText(
                                    context,
                                    context.getString(R.string.msg_updated),
                                    Toast.LENGTH_SHORT
                                ).show()
                                onBackClick()
                            } else {
                                Toast.makeText(
                                    context,
                                    "Isi dulu semua bos!",
                                    Toast.LENGTH_SHORT
                                ).show()
                            }
                        }
                    ) {
                        Icon(
                            imageVector = Icons.Default.Check,
                            contentDescription = stringResource(R.string.btn_update)
                        )
                    }

                    IconButton(onClick = { expanded = true }) {
                        Icon(
                            imageVector = Icons.Default.MoreVert,
                            contentDescription = stringResource(R.string.lainnya)
                        )
                    }

                    DropdownMenu(
                        expanded = expanded,
                        onDismissRequest = { expanded = false }
                    ) {
                        DropdownMenuItem(
                            text = { Text(stringResource(R.string.hapus)) },
                            onClick = {
                                expanded = false
                                openDialog = true
                            }
                        )
                    }
                }
            )
        }
    ) { padding ->
        Column(
            modifier = Modifier
                .padding(padding)
                .padding(16.dp)
        ) {
            OutlinedTextField(
                value = nama,
                onValueChange = { nama = it },
                label = { Text(stringResource(R.string.label_nama)) },
                modifier = Modifier.fillMaxWidth()
            )

            OutlinedTextField(
                value = nominal,
                onValueChange = { nominal = it },
                label = { Text(stringResource(R.string.label_nominal)) },
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(top = 8.dp)
            )

            Text(
                text = stringResource(R.string.label_kategori),
                modifier = Modifier.padding(top = 16.dp)
            )

            options.forEach { text ->
                Row(verticalAlignment = Alignment.CenterVertically) {
                    RadioButton(
                        selected = text == kategori,
                        onClick = { kategori = text }
                    )
                    Text(text = text)
                }
            }
        }
    }
}