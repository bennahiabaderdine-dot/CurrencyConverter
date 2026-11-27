package com.example.currencyconverter

import android.os.Bundle
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import android.widget.ArrayAdapter
import com.example.currencyconverter.databinding.ActivityMainBinding
import java.util.Locale
class MainActivity : AppCompatActivity() {
    private lateinit var binding:ActivityMainBinding
    private val taux =mapOf(
        "EUR" to 1.0,
        "USD" to 1.17,
        "TND" to 3.40,
        "GBP" to 0.87,
        "JPY" to 172.50,
        "CAD" to 1.62
    )
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding=ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)
        remplirDevises()
        initialiserClavier()
        binding.btnConvertir.setOnClickListener {
            effectuerConversion()
        }
        binding.btnInverser.setOnClickListener {
            inverserDevises()
        }
    }
    private fun remplirDevises() {
        val adapter = ArrayAdapter.createFromResource(this,
            R.array.devises, android.R.layout.simple_spinner_item)
        adapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item)
        binding.spDeviseSource.adapter=adapter
        binding.spDeviseCible.adapter=adapter
        binding.spDeviseSource.setSelection(0)
        binding.spDeviseCible.setSelection(1)
    }
    private fun initialiserClavier() {
        binding.btn0.setOnClickListener { ajouterCaractere("0") }
        binding.btn1.setOnClickListener { ajouterCaractere("1") }
        binding.btn2.setOnClickListener { ajouterCaractere("2") }
        binding.btn3.setOnClickListener { ajouterCaractere("3") }
        binding.btn4.setOnClickListener { ajouterCaractere("4") }
        binding.btn5.setOnClickListener { ajouterCaractere("5") }
        binding.btn6.setOnClickListener { ajouterCaractere("6") }
        binding.btn7.setOnClickListener { ajouterCaractere("7") }
        binding.btn8.setOnClickListener { ajouterCaractere("8") }
        binding.btn9.setOnClickListener { ajouterCaractere("9") }
        binding.btnPoint.setOnClickListener {
            ajouterCaractere(".")
        }
        binding.btnC.setOnClickListener {
            binding.tvMontant.text="0"
            binding.tvResultat.text=""
        }
    }
    private fun ajouterCaractere(c:String) {
        val montantActuel=binding.tvMontant.text.toString()
        if (montantActuel.length >=10) {
            return
        }
        if (c=="." && montantActuel.contains(".")) {
            return
        }
        if (montantActuel=="0" && c!=".") {
            binding.tvMontant.text=c
        } else{
            binding.tvMontant.text=montantActuel+c
        }
        binding.tvResultat.text=""
    }
    private fun convertir(
        montant:Double,
        source:String,
        cible:String):Double{
        val tauxSource=taux[source]?:1.0
        val tauxCible=taux[cible]?:1.0
        val montantEuro=montant/tauxSource
        return montantEuro * tauxCible
    }
    private fun effectuerConversion() {
        val montant = binding.tvMontant.text.toString().toDoubleOrNull()
        if (montant==null || montant==0.0) {
            Toast.makeText(this,getString(R.string.erreur_montant),Toast.LENGTH_SHORT
            ).show()

            return
        }
        val source=binding.spDeviseSource.selectedItem.toString()
        val cible=binding.spDeviseCible.selectedItem.toString()
        val resultat=convertir(montant,source,cible)
        binding.tvResultat.text = String.format(
            Locale.US, "%.2f", resultat
        )
    }
    private fun inverserDevises() {
        val ancienneSource=binding.spDeviseSource.selectedItemPosition
        val ancienneCible=binding.spDeviseCible.selectedItemPosition
        binding.spDeviseSource.setSelection(ancienneCible)
        binding.spDeviseCible.setSelection(ancienneSource)
        if (binding.tvResultat.text.isNotEmpty()) {
            effectuerConversion()
        }
    }
}