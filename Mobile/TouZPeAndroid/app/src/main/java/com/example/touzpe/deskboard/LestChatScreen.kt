package com.example.touzpe.deskboard

import android.app.ProgressDialog
import android.content.Context
import android.content.Intent
import androidx.appcompat.app.AppCompatActivity
import android.os.Bundle
import android.widget.EditText
import android.widget.ImageView
import android.widget.RelativeLayout
import android.widget.TextView
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.example.touzpe.R
import com.example.touzpe.adapter.AdapterMyTicketes
import com.example.touzpe.utils.Constants
import com.example.touzpe.utils.PrefManager
import com.example.touzpe.utils.Utitlity
import com.example.touzpe.web_service.APIService
import com.example.touzpe.web_service.RetrofitBuilder
import com.google.android.material.floatingactionbutton.FloatingActionButton
import com.google.gson.JsonObject
import com.security.savehumanity.Model.DataItem
import com.smartpay.web_service.model.SupportResponseModel
import com.smartpay.web_service.model.ticket_list
import retrofit2.Call
import retrofit2.Callback
import retrofit2.Response

class LestChatScreen : AppCompatActivity() {
    var context: Context? = null
    lateinit var fab: FloatingActionButton
    var progressDialog: ProgressDialog? = null
    var prefManager: PrefManager? = null
    lateinit var supportChatListadapter: AdapterMyTicketes
    lateinit var chatList: ArrayList<ticket_list>
    var ticketId = ""

    private lateinit var tvTitle: TextView
    private lateinit var ivBack: ImageView
    var supportTicketId = ""
    var titles = ""
    var status = ""
    lateinit var supportRecycler: RecyclerView
    lateinit var commentLl: RelativeLayout
    lateinit var messageEt: EditText
    lateinit var sendIv: ImageView
    lateinit var supportList: ArrayList<DataItem>


    lateinit var allTv: TextView
    lateinit var pendingTv: TextView
    lateinit var closedTv: TextView
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_lest_chat_screen)
        bindview()
    }


    private fun bindview() {
        tvTitle = findViewById(R.id.tv_titile);
        ivBack = findViewById(R.id.iv_back)
        prefManager = PrefManager(this)
        fab = findViewById(R.id.addFab)
        supportRecycler = findViewById(R.id.supportRecycler)

        progressDialog = Utitlity.getInstance().getProgressDialog(this, Constants.p_dialog_mgs)

        allTv = findViewById(R.id.allTv);
        pendingTv = findViewById(R.id.pendingTv);
        closedTv = findViewById(R.id.closedTv);

        supportList = ArrayList()


        ivBack.setOnClickListener {
            onBackPressed()
        }

        fab.setOnClickListener {
            startActivity(Intent(this, SupportUsChat::class.java))
        }

        tvTitle.setText("Support")
        chatList = ArrayList()



        SetList()
    }

    private fun supportPageLoad() {
        try {
            progressDialog!!.show()
            val jsonObject = JsonObject()
            jsonObject.addProperty("session_token", prefManager!!.getString(Constants.userID))
            val loginResponseCall: Call<SupportResponseModel>
            loginResponseCall = (RetrofitBuilder.getRetrofitInstance()
                .create(APIService::class.java) as APIService).supportDetails(jsonObject)
            loginResponseCall.enqueue(object : Callback<SupportResponseModel?> {
                override fun onResponse(
                    call: Call<SupportResponseModel?>,
                    response: Response<SupportResponseModel?>
                ) {
                    chatList.clear()
                    progressDialog!!.dismiss()
                    if (response.body()!!.status == true) {

                        allTv.setText(response.body()!!.tickets_all)
                        pendingTv.setText(response.body()!!.tickets_pending )
                        closedTv.setText(response.body()!!.tickets_closed)

                        //  chatList.addAll(response.body()!!.data)
                        chatList.addAll((response.body() as SupportResponseModel?)!!.data as ArrayList<ticket_list>)




                        supportChatListadapter.notifyDataSetChanged()

                    } else {
                        Utitlity.getInstance()
                            .showSnackBar(response.body()!!.statusDesc, this@LestChatScreen)
                    }

                }

                override fun onFailure(call: Call<SupportResponseModel?>, t: Throwable) {
                    progressDialog!!.dismiss()
                }
            })
            return
        } catch (e: Exception) {
            e.printStackTrace()
            return
        }
    }

    private fun SetList() {
        val horizontalLayout1: LinearLayoutManager =
            LinearLayoutManager(this, RecyclerView.VERTICAL, false)
        supportRecycler.setLayoutManager(horizontalLayout1)



        supportChatListadapter = AdapterMyTicketes(this, chatList)

        supportRecycler.setAdapter(supportChatListadapter)
    }


    override fun onStart() {
        super.onStart()
        supportPageLoad()
    }
}