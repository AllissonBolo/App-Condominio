package br.sp.etec.sebrae

import android.os.Bundle
import android.view.MenuItem
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.appcompat.widget.Toolbar
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import br.sp.etec.sebrae.adapter.ReservaAdapter
import br.sp.etec.sebrae.model.Reserva

class ReservaActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_reserva)

        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

        val toolbar = findViewById<Toolbar>(R.id.toolbarReserva)

        setSupportActionBar(toolbar)
        supportActionBar?.setDisplayShowHomeEnabled(true)
        supportActionBar?.setDisplayHomeAsUpEnabled(true)

        val recycler = findViewById<RecyclerView>(R.id.recyclerReserva)

        recycler.layoutManager = LinearLayoutManager(this)

        val reservas = listOf(

            Reserva(1,"Academia"),
            Reserva(2,"Brinquedoteca"),
            Reserva(3,"Churrasqueira"),
            Reserva(4,"Salão de Festa"),
            Reserva(5,"Salão de Jogos")

        )

        recycler.adapter = ReservaAdapter(reservas)

    }

    override fun onOptionsItemSelected(item: MenuItem): Boolean {

        return when(item.itemId){

            android.R.id.home ->{

                finish()
                true

            }

            else -> super.onOptionsItemSelected(item)

        }

    }

}