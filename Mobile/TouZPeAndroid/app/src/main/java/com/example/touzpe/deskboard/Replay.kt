package com.example.touzpe.deskboard

import android.app.ProgressDialog
import android.content.Context
import androidx.appcompat.app.AppCompatActivity
import android.os.Bundle
import android.widget.EditText
import android.widget.ImageView
import android.widget.RelativeLayout
import android.widget.TextView
import androidx.recyclerview.widget.DefaultItemAnimator
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.example.touzpe.R
import com.example.touzpe.adapter.LetsChatAdapter
import com.example.touzpe.utils.Constants
import com.example.touzpe.utils.PrefManager
import com.example.touzpe.utils.Utitlity
import com.example.touzpe.web_service.APIService
import com.example.touzpe.web_service.RetrofitBuilder
import com.google.gson.JsonObject
import com.security.savehumanity.Model.SupportChatListResponse
import com.security.savehumanity.Model.chat_list
import retrofit2.Call
import retrofit2.Callback
import retrofit2.Response

class Replay : AppCompatActivity() {
    var context: Context? = null
    var progressDialog: ProgressDialog? = null
    var prefManager: PrefManager? = null
    lateinit var supportChatListadapter: LetsChatAdapter
    lateinit var chatList: ArrayList<chat_list>
    var supportTicketId = ""
    var titicketId = ""
    var status = ""
    lateinit var supportRecycler: RecyclerView
    lateinit var commentLl: RelativeLayout
    lateinit var messageEt: EditText
    lateinit var sendIv: ImageView
    private lateinit var iv_back: ImageView
    private lateinit var tv_title: TextView
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_replay)
        bindview()
    }
    private fun bindview(){
        context = this
        tv_title = findViewById(R.id.tv_titile);
        iv_back = findViewById(R.id.iv_back)
        supportRecycler = findViewById(R.id.supportRecycler)
        prefManager = PrefManager(this)
        progressDialog = Utitlity.getInstance().getProgressDialog(this, Constants.p_dialog_mgs)
        supportTicketId = intent.getStringExtra("offerId").toString()
        sendIv = findViewById(R.id.sendIv)
        messageEt = findViewById(R.id.messageEt)

        iv_back.setOnClickListener {
            onBackPressed()
        }
        tv_title.setText("Ticket Details ")

        chatList = ArrayList()



        sendIv.setOnClickListener {
            val message = messageEt.text.toString().trim()
            if (message.isEmpty()) {
                // Utitlity.getInstance.showSnackBar( getString(R.string.please_enter_something), this)


                Utitlity.getInstance().showSnackBar("Please enter message", this@Replay)
            }else{

                sendMessage(message)
            }



        }
        getMessageList()
        SetList()

    }


    private fun getMessageList() {
        try {
            this.progressDialog!!.show()
            val jsonObject = JsonObject()
            jsonObject.addProperty("session_token", prefManager!!.getString(Constants.userID))
            jsonObject.addProperty("ticket_id", supportTicketId)
            val loginResponseCall: Call<SupportChatListResponse>
            loginResponseCall = (RetrofitBuilder.getRetrofitInstance().create(APIService::class.java) as APIService).supportDetailsOfChant(jsonObject)
            loginResponseCall.enqueue(object : Callback<SupportChatListResponse?> {
                override fun onResponse(call: Call<SupportChatListResponse?>, response: Response<SupportChatListResponse?>) {
                    progressDialog!!.dismiss()
                    chatList.clear()
                    if (!(response.body() as SupportChatListResponse?)!!.status!!) {
                        Utitlity.getInstance().showSnackBar((response.body() as SupportChatListResponse?)!!.status_desc, this@Replay)
                    } else {
                        chatList.addAll((response.body() as SupportChatListResponse?)!!.chatlist as ArrayList<chat_list>)
                        chatList.reverse()
//                        // Collections.sort(chatList, Comparator<DataItems> { o1, o2 -> o2.DateSupport!!.compareTo(o1.DateSupport!!) })
                    }
                    supportChatListadapter.notifyDataSetChanged()
                }

                override fun onFailure(call: Call<SupportChatListResponse?>, t: Throwable) {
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
            LinearLayoutManager(this, RecyclerView.VERTICAL, true)
        supportRecycler.setLayoutManager(horizontalLayout1)

        supportChatListadapter =  LetsChatAdapter(this)
        supportChatListadapter.movies = chatList
        supportRecycler.setItemAnimator(DefaultItemAnimator())
        supportRecycler.setAdapter(supportChatListadapter)
    }


    private fun sendMessage(message: String) {
        try {
            this.progressDialog!!.show()
            val jsonObject = JsonObject()
            jsonObject.addProperty("session_token", prefManager!!.getString(Constants.userID))
            jsonObject.addProperty("ticket_id", supportTicketId)
            jsonObject.addProperty("ip_address",  Utitlity.getLocalIpAddress())
            jsonObject.addProperty("reply_message", message)
            val loginResponseCall: Call<SupportChatListResponse>
            loginResponseCall = (RetrofitBuilder.getRetrofitInstance().create(APIService::class.java) as APIService).replyOfTicket(jsonObject)
            loginResponseCall.enqueue(object : Callback<SupportChatListResponse?> {
                override fun onResponse(call: Call<SupportChatListResponse?>, response: Response<SupportChatListResponse?>) {
                    progressDialog!!.dismiss()
                    //  chatList.clear()
                    if (!(response.body() as SupportChatListResponse?)!!.status!!) {
                        Utitlity.getInstance().showSnackBar((response.body() as SupportChatListResponse?)!!.status_desc, this@Replay)
                    } else {
                        messageEt.setText("")
                        Utitlity.getInstance().showSnackBar((response.body() as SupportChatListResponse?)!!.status_desc, this@Replay)
//                        // Collections.sort(chatList, Comparator<DataItems> { o1, o2 -> o2.DateSupport!!.compareTo(o1.DateSupport!!) })
                        getMessageList()
                    }

                }

                override fun onFailure(call: Call<SupportChatListResponse?>, t: Throwable) {
                    progressDialog!!.dismiss()
                }
            })
            return
        } catch (e: Exception) {
            e.printStackTrace()
            return
        }
    }
}