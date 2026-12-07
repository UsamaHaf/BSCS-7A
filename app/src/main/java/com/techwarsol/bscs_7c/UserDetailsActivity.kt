package com.techwarsol.bscs_7c

import android.os.Bundle
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import com.bumptech.glide.Glide
import com.google.gson.Gson
import com.techwarsol.bscs_7c.Model.ApiUser
import com.techwarsol.bscs_7c.databinding.ActivityApiUserBinding
import com.techwarsol.bscs_7c.databinding.ActivityUserDetailsBinding

class UserDetailsActivity : AppCompatActivity() {

    lateinit var binding: ActivityUserDetailsBinding


    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_user_details)

        binding = ActivityUserDetailsBinding.inflate(layoutInflater)
        setContentView(binding.root)

        val getUserJsonData = intent.getStringExtra("USER_MODEL")

        if(getUserJsonData !=null){

            val userData = Gson().fromJson(getUserJsonData , ApiUser::class.java)

            val userName = userData.firstName + " - " + userData.lastName
            val userCompany = userData.company.title
            val userEmail = userData.email
            val  image = userData.image

            binding.receiveText.text = "UserName: ${userName} \n UserCompany: ${userCompany} \n UserEmail: ${userEmail}"


            //Load Network Image
            Glide.with(this@UserDetailsActivity)
                .load(image)
                .circleCrop()
                .placeholder(R.drawable.account)
                .error(R.drawable.logout)
                .into(binding.getImage)




        }else{
            Toast.makeText(this , "Failed Model Data", Toast.LENGTH_SHORT).show()
        }



    }
}