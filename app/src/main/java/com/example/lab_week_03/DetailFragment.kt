package com.example.lab_week_03

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Button
import android.widget.TextView
import androidx.fragment.app.Fragment
import androidx.navigation.findNavController

class DetailFragment : Fragment() {

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        return inflater.inflate(R.layout.fragment_detail, container, false)
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        // Ambil id kopi dari arguments
        val coffeeId = arguments?.getInt(ListFragment.COFFEE_ID, 0) ?: 0

        // Tampilkan data sesuai id
        setCoffeeData(view, coffeeId)

        // Tombol back untuk kembali ke ListFragment
        val btnBack = view.findViewById<Button>(R.id.btn_back)
        btnBack.setOnClickListener {
            it.findNavController().navigateUp()
        }
    }

    private fun setCoffeeData(view: View, coffeeId: Int) {
        val titleView = view.findViewById<TextView>(R.id.coffee_title)
        val descView = view.findViewById<TextView>(R.id.coffee_description)

        when (coffeeId) {
            R.id.affogato -> {
                titleView.text = "Affogato"
                descView.text = "Affogato adalah kopi dengan es krim vanilla di atasnya."
            }
            R.id.americano -> {
                titleView.text = "Americano"
                descView.text = "Americano adalah espresso ditambah air panas."
            }
            R.id.latte -> {
                titleView.text = "Latte"
                descView.text = "Latte adalah campuran espresso dan susu steamed."
            }
            R.id.cappuccino -> {
                titleView.text = "Cappuccino"
                descView.text = "Cappuccino adalah espresso dengan busa susu tebal."
            }
            R.id.mocha -> {
                titleView.text = "Mocha"
                descView.text = "Mocha adalah campuran kopi, susu, dan cokelat."
            }
        }
    }

    companion object {
        const val COFFEE_ID = "COFFEE_ID"
    }
}
