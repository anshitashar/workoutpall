package com.example.workoutpall
import android.annotation.SuppressLint
import android.app.Dialog
import android.content.Intent
import android.os.Bundle
import android.widget.TextView
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import androidx.lifecycle.ViewModelProvider
import com.example.workoutpall.data.workviewModel
import com.example.workoutpall.databinding.ActivityAchivementBinding
import com.google.firebase.auth.FirebaseAuth
import com.google.firebase.firestore.FirebaseFirestore
import java.text.SimpleDateFormat
import java.util.Date
import java.util.Locale

class Achivement : AppCompatActivity() {
    private lateinit var firebaseAuth: FirebaseAuth
    private lateinit var firebaseFirestore: FirebaseFirestore
    private lateinit var binding: ActivityAchivementBinding
    private lateinit var viewModel: workviewModel
    @SuppressLint("SetTextI18n")
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityAchivementBinding.inflate(layoutInflater)
        setContentView(binding.root)
        val sdf = SimpleDateFormat("yyyy-MM-dd", Locale.getDefault())
        val currentDate = sdf.format(Date())
        val sd = SimpleDateFormat("yyyy-MM",Locale.getDefault())
        val currentmonth=sd.format(Date())
        val list=currentmonth.split("-")
        val calender = binding.calendarView
        firebaseAuth=FirebaseAuth.getInstance()
        val user = firebaseAuth.currentUser
        val uid = user!!.uid
        val db = FirebaseFirestore.getInstance()
        val ref =db.collection("goal").document(uid).get()
        ref.addOnSuccessListener { document->
            val daily = document.getDouble("daily")
            val monthly=document.getDouble("monthcal")
            binding.daily.setText("Today's Goal : " + daily.toString()+"Cal")
            binding.monthly.setText("Month's Goal : "+document.getDouble("monthcal").toString()+"Cal")
            val boxe : Dialog =Dialog(this)
            boxe.setContentView(R.layout.congratulation)
            viewModel.readDaydata.observe(this){data->
                data.forEach{element->
                    val date = element.DATE
                    if (date== currentDate){
                        if (daily== element.daycalories){
                            boxe.findViewById<TextView>(R.id.congrats).text="You Have Completed Your Daily Goal!!"
                            boxe.show()
                        } } } }
            viewModel.read.observe(this){data->
                data.forEach{element->
                    val month = element.month
                    if (month==currentmonth){
                        if (monthly!!.toInt()==element.Tc){
                            boxe.findViewById<TextView>(R.id.congrats).text="You Have Completed Your Monthly Goal!!"
                            boxe.show()
                        } } } } }
        viewModel= ViewModelProvider(this).get(workviewModel::class.java)
        calender.setOnDateChangeListener { _, year, month, dayOfMonth ->
            val selectedDate = "$year-${month + 1}-$dayOfMonth"
            val sdf = SimpleDateFormat("yyyy-MM-dd", Locale.getDefault())
            val currentDate = sdf.format(Date())
            if(currentDate==selectedDate){
            Toast.makeText(this, "Selected Date: $selectedDate", Toast.LENGTH_SHORT).show()}
            viewModel.readDaydata.observe(this){data->
                data.forEach{element->
                    var date = element.DATE
                    val list = date.split("-")
                    val year=list[0].toInt().toString()
                    val month = list[1].toInt().toString()
                    val day =list[2].toInt().toString()
                    val datee="$year-$month-$day"
                    if (datee==selectedDate){
                        val box : Dialog=Dialog(this)
                        box.setContentView(R.layout.datetodatecal)
                        val daycal= box.findViewById<TextView>(R.id.daycal)
                        val timer = box.findViewById<TextView>(R.id.timerr)
                        daycal.text=element.daycalories.toLong().toString()+"Calories burned "
                        timer.text=(element.time/60).toLong().toString()+"min spent in workout"
                        box.show()
                    }
                }
            }
        }

        viewModel.read.observe(this) { data ->
            data.forEach{ element->
                val monthYear = element.month
                val l=monthYear.split("-")
                if(l[1]==list[1]){
                    if (l[1] == "01") {binding.TEXT.text="January"
                        binding.monthcal.text=element.Tc.toString()}
                    if (l[1].toInt() == 2){binding.TEXT.text="Febuary"
                        binding.monthcal.text=element.Tc.toString()}
                    if (l[1].toInt() == 3){binding.TEXT.text="March"
                        binding.monthcal.text=element.Tc.toString()}
                    if (l[1].toInt() == 4){binding.TEXT.text="April"
                        binding.monthcal.text=element.Tc.toString()}
                    if (l[1].toInt() == 5){binding.TEXT.text="May"
                        binding.monthcal.text=element.Tc.toString()}
                    if (l[1].toInt() == 6){binding.TEXT.text="June"
                        binding.monthcal.text=element.Tc.toString()}
                    if (l[1].toInt() == 7){binding.TEXT.text="July"
                        binding.monthcal.text=element.Tc.toString()}
                    if (l[1].toInt() == 8){binding.TEXT.text="August"
                        binding.monthcal.text=element.Tc.toString()}
                    if (l[1].toInt() == 9){binding.TEXT.text="September"
                        binding.monthcal.text=element.Tc.toString()}
                    if (l[1].toInt() == 10){binding.TEXT.text="October"
                        binding.monthcal.text=element.Tc.toString()}
                    if (l[1].toInt() == 11){binding.TEXT.text="November"
                        binding.monthcal.text=element.Tc.toString()}
                    if (l[1].toInt() == 12){binding.TEXT.text="December"
                        binding.monthcal.text=element.Tc.toString()}
                }
            }
            binding.button.setOnClickListener{
                val intent = Intent(this, goalsetting::class.java)
                startActivity(intent)
            }

        }
    }
}
