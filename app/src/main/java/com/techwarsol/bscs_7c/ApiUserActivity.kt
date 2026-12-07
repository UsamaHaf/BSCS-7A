package com.techwarsol.bscs_7c

import android.content.Intent
import android.os.Bundle
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import com.google.gson.Gson
import com.techwarsol.bscs_7c.Adapter.ApiUserAdapter
import com.techwarsol.bscs_7c.Interfaces.RetrofitClient
import com.techwarsol.bscs_7c.Interfaces.onUserClickListener
import com.techwarsol.bscs_7c.Model.ApiUser
import com.techwarsol.bscs_7c.Model.UserResponse
import com.techwarsol.bscs_7c.databinding.ActivityApiUserBinding
import com.techwarsol.bscs_7c.databinding.ActivityRegistrationBinding
import retrofit2.Call
import retrofit2.Callback
import retrofit2.Response

class ApiUserActivity : AppCompatActivity() , onUserClickListener {

    lateinit var binding: ActivityApiUserBinding

    var userList = ArrayList<ApiUser>()
    lateinit var userAdapter: ApiUserAdapter


    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_api_user)

        binding = ActivityApiUserBinding.inflate(layoutInflater)
        setContentView(binding.root)

        fetchUser()
        userAdapter = ApiUserAdapter(userList, this)
        binding.rvAPIUser.adapter = userAdapter

    }

    private fun fetchUser() {
        val call = RetrofitClient.apiService.getUsers()

        call.enqueue(object : Callback<UserResponse> {
            override fun onResponse(call: Call<UserResponse?>, response: Response<UserResponse?>) {
                if(response.isSuccessful && response.body() != null){
                    userList.clear()
                    userList.addAll(response.body()!!.users)
                    userAdapter.notifyDataSetChanged()

                }else{
                    Toast.makeText(this@ApiUserActivity, "Response: ${response.code()}" , Toast.LENGTH_SHORT).show()

                }
            }

            override fun onFailure(p0: Call<UserResponse?>, p1: Throwable) {
                Toast.makeText(this@ApiUserActivity, "Response Failed" , Toast.LENGTH_SHORT).show()

            }
        })
    }

    override fun onUserClick(user: ApiUser) {

        // convert ApiUser model into JSON String
        val userJSON = Gson().toJson(user)

        //with the help of Intent Send Data to next activity
        val intent = Intent(this@ApiUserActivity , UserDetailsActivity::class.java)
        intent.putExtra("USER_MODEL" , userJSON)
        startActivity(intent)

        //

    }
}