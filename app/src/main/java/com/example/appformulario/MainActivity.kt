package com.example.appformulario

import android.os.Bundle
import android.view.View
import android.widget.*
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.constraintlayout.widget.ConstraintLayout // This is the missing import
import com.google.android.material.textfield.TextInputEditText

class MainActivity : AppCompatActivity() {

    private lateinit var sectionUsuarios: LinearLayout
    private lateinit var sectionProductos: ConstraintLayout
    private lateinit var spinnerCategoria: Spinner

    // User Form fields
    private lateinit var txtNombreUsuario: TextInputEditText
    private lateinit var txtCorreoUsuario: TextInputEditText
    private lateinit var txtPasswordUsuario: TextInputEditText
    private lateinit var rbMasculino: RadioButton
    private lateinit var chkTerminosUsuario: CheckBox

    // Product Form fields
    private lateinit var txtNombreProducto: TextInputEditText
    private lateinit var txtPrecio: TextInputEditText
    private lateinit var chkDisponibilidad: CheckBox

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_main)

        // Find views by their IDs
        initializeViews()
        setupListeners()
        setupSpinner()
    }

    private fun initializeViews() {
        sectionUsuarios = findViewById(R.id.sectionUsuarios)
        sectionProductos = findViewById(R.id.sectionProductos)

        // User Form
        txtNombreUsuario = findViewById(R.id.txtNombreUsuario)
        txtCorreoUsuario = findViewById(R.id.txtCorreoUsuario)
        txtPasswordUsuario = findViewById(R.id.txtPasswordUsuario)
        rbMasculino = findViewById(R.id.rbMasculino)
        chkTerminosUsuario = findViewById(R.id.chkTerminosUsuario)

        // Product Form
        txtNombreProducto = findViewById(R.id.txtNombreProducto)
        txtPrecio = findViewById(R.id.txtPrecio)
        spinnerCategoria = findViewById(R.id.spinnerCategoria)
        chkDisponibilidad = findViewById(R.id.chkDisponibilidad)
    }

    private fun setupListeners() {
        findViewById<Button>(R.id.btnRegistrarUsuario).setOnClickListener {
            if (validarFormularioUsuario()) {
                val genero = if (rbMasculino.isChecked) "Masculino" else "Femenino"
                val mensaje = "Usuario registrado:\n" +
                        "Nombre: ${txtNombreUsuario.text}\n" +
                        "Correo: ${txtCorreoUsuario.text}\n" +
                        "Género: $genero"
                Toast.makeText(this, mensaje, Toast.LENGTH_LONG).show()
                limpiarFormularioUsuario()

                sectionUsuarios.visibility = View.GONE
                sectionProductos.visibility = View.VISIBLE
            }
        }

        findViewById<Button>(R.id.btnRegresarUsuarios).setOnClickListener {
            sectionProductos.visibility = View.GONE
            sectionUsuarios.visibility = View.VISIBLE
        }

        findViewById<Button>(R.id.btnGuardarProducto).setOnClickListener {
            if (validarFormularioProducto()) {
                val categoria = spinnerCategoria.selectedItem.toString()
                val disponibilidad = if (chkDisponibilidad.isChecked) "Disponible" else "No disponible"
                val mensaje = "Producto guardado:\n" +
                        "Nombre: ${txtNombreProducto.text}\n" +
                        "Precio: $${txtPrecio.text}\n" +
                        "Categoría: $categoria\n" +
                        "Estado: $disponibilidad"
                Toast.makeText(this, mensaje, Toast.LENGTH_LONG).show()
                limpiarFormularioProducto()
            }
        }
    }

    private fun setupSpinner() {
        val categorias = arrayOf("Electrónicos", "Ropa", "Hogar", "Deportes", "Libros", "Otros")
        val adapter = ArrayAdapter(this, android.R.layout.simple_spinner_item, categorias)
        adapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item)
        spinnerCategoria.adapter = adapter
    }

    private fun validarFormularioUsuario(): Boolean {
        if (txtNombreUsuario.text.isNullOrBlank()) {
            Toast.makeText(this, "Por favor ingrese el nombre", Toast.LENGTH_SHORT).show()
            return false
        }
        if (txtCorreoUsuario.text.isNullOrBlank()) {
            Toast.makeText(this, "Por favor ingrese el correo", Toast.LENGTH_SHORT).show()
            return false
        }
        if (txtPasswordUsuario.text.isNullOrBlank()) {
            Toast.makeText(this, "Por favor ingrese la contraseña", Toast.LENGTH_SHORT).show()
            return false
        }
        if (!chkTerminosUsuario.isChecked) {
            Toast.makeText(this, "Debe aceptar los términos y condiciones", Toast.LENGTH_SHORT).show()
            return false
        }
        return true
    }

    private fun validarFormularioProducto(): Boolean {
        if (txtNombreProducto.text.isNullOrBlank()) {
            Toast.makeText(this, "Por favor ingrese el nombre del producto", Toast.LENGTH_SHORT).show()
            return false
        }
        if (txtPrecio.text.isNullOrBlank()) {
            Toast.makeText(this, "Por favor ingrese el precio", Toast.LENGTH_SHORT).show()
            return false
        }
        try {
            txtPrecio.text.toString().toDouble()
        } catch (e: NumberFormatException) {
            Toast.makeText(this, "Por favor ingrese un precio válido", Toast.LENGTH_SHORT).show()
            return false
        }
        return true
    }

    private fun limpiarFormularioUsuario() {
        txtNombreUsuario.text?.clear()
        txtCorreoUsuario.text?.clear()
        txtPasswordUsuario.text?.clear()
        rbMasculino.isChecked = true
        chkTerminosUsuario.isChecked = false
    }

    private fun limpiarFormularioProducto() {
        txtNombreProducto.text?.clear()
        txtPrecio.text?.clear()
        spinnerCategoria.setSelection(0)
        chkDisponibilidad.isChecked = false
    }
}