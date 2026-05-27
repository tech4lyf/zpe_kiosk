package com.example.touzpe.fragment

import android.content.Intent
import android.os.Bundle
import androidx.fragment.app.Fragment
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.RelativeLayout
import androidx.cardview.widget.CardView
import com.example.touzpe.R
import com.example.touzpe.deskboard.AmountTransafer
import com.example.touzpe.recharges.AEPSHistory
import com.example.touzpe.recharges.DMTReport
import com.example.touzpe.recharges.MATMReport
import com.example.touzpe.recharges.MyTransactionsHistroy
import com.example.touzpe.recharges.PayOutHistory
import com.example.touzpe.wallet.AddFund2
import com.example.touzpe.wallet.AddFundActivity
import com.example.touzpe.wallet.AddedFundList
import com.example.touzpe.wallet.GenrateQRCode
import com.example.touzpe.wallet.MyWalletStatment
import com.example.touzpe.wallet.MyWithDrawList
import com.example.touzpe.wallet.ScanQrCode
import com.example.touzpe.wallet.WithDrawMoney

class WalletFragment : Fragment() {
    private lateinit var root: View
    private lateinit var cardviewMyWallet: CardView
    private lateinit var cardViewMyWalletStatemtn: CardView
    private lateinit var cardviewAddfunStatment: CardView
    private lateinit var cardviewAddfund: RelativeLayout
    private lateinit var cardviewAddPayment: RelativeLayout
    private lateinit var layoutAddFundReport: RelativeLayout
    private lateinit var layoutWithDrawFundReport: RelativeLayout
    private lateinit var rlPassbookLayout: RelativeLayout
    private lateinit var rlLayoutScaneQRCode: RelativeLayout
    private lateinit var rlReportTraansations: RelativeLayout
    private lateinit var rlLayoutGenrateQRCode: RelativeLayout
    private lateinit var layoutWithdrawFund: RelativeLayout
    private lateinit var rlAmountTransafer: RelativeLayout
    private lateinit var layoutReport: CardView
    private lateinit var layoutGenrateQRCode: CardView
    private lateinit var layoutScaneQRCode: CardView
    private lateinit var rlAEPSHistory:RelativeLayout
    private lateinit var rlMAtmReport:RelativeLayout
    private lateinit var rlDmtmlayout:RelativeLayout
    private lateinit var rlPayoutHistory:RelativeLayout
    private lateinit var rlUPIHistory:RelativeLayout


    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        // Inflate the layout for this fragment
        root = inflater.inflate(R.layout.fragment_wallet, container, false)
        bindview()
        return  root
    }

    private fun  bindview(){
        // cardviewMyWallet = root.findViewById(R.id.cardviewAddFundByRecipt)
        cardViewMyWalletStatemtn = root.findViewById(R.id.cardViewAddFundByPg)
        cardviewAddfunStatment = root.findViewById(R.id.layoutFundAddedReport)
        cardviewAddfund = root.findViewById(R.id.layoutAddfundLayout)
        cardviewAddPayment = root.findViewById(R.id.addFundLayoutPg)
        layoutAddFundReport = root.findViewById(R.id.layoutAddFundReport)
        layoutReport = root.findViewById(R.id.layoutReport)
        layoutGenrateQRCode = root.findViewById(R.id.layoutGenrateQRCode)
        layoutScaneQRCode = root.findViewById(R.id.layoutScaneQRCode)
        layoutWithDrawFundReport = root.findViewById(R.id.layoutWithDrawFundReport)
        layoutWithdrawFund = root.findViewById(R.id.layoutWithdrawFund)
        rlLayoutGenrateQRCode = root.findViewById(R.id.rlLayoutGenrateQRCode)
        rlLayoutScaneQRCode = root.findViewById(R.id.rlLayoutScaneQRCode)
        rlPassbookLayout = root.findViewById(R.id.rlPassbookLayout)
        rlReportTraansations = root.findViewById(R.id.rlReportTraansations)
        rlAmountTransafer = root.findViewById(R.id.rlAmountTransafer)
        rlAEPSHistory = root.findViewById(R.id.rlAEPSHistory)
        rlMAtmReport = root.findViewById(R.id.rlMAtmReport)
        rlDmtmlayout= root.findViewById(R.id.rlDmtmlayout)
        rlPayoutHistory= root.findViewById(R.id.rlPayoutHistory)
        rlUPIHistory= root.findViewById(R.id.rlUPIHistory)

        rlLayoutGenrateQRCode.setOnClickListener {
            startActivity(Intent(context, GenrateQRCode::class.java))
        }
        rlAmountTransafer.setOnClickListener {
            startActivity(Intent(context, AmountTransafer::class.java))
        }
        rlPayoutHistory.setOnClickListener {
            startActivity(Intent(context, PayOutHistory::class.java).putExtra("type","PAYOUT"))
        }
        rlUPIHistory.setOnClickListener {
            startActivity(Intent(context, PayOutHistory::class.java).putExtra("type","UPI"))
        }

        cardviewAddPayment.setOnClickListener {
            startActivity(Intent(context, AddFund2::class.java))
        }
        rlMAtmReport.setOnClickListener {
            startActivity(Intent(context, MATMReport::class.java))

        }

        rlDmtmlayout.setOnClickListener {
            startActivity(Intent(context,DMTReport::class.java))
        }

        rlPassbookLayout.setOnClickListener {
            startActivity(Intent(context, MyWalletStatment::class.java))

        }
        rlReportTraansations.setOnClickListener {
            startActivity(Intent(context, MyTransactionsHistroy::class.java))
        }
        rlLayoutScaneQRCode.setOnClickListener {
            startActivity(Intent(context, ScanQrCode::class.java))

        }


        rlAEPSHistory.setOnClickListener {
            startActivity(Intent(context,AEPSHistory::class.java))
        }

        layoutAddFundReport.setOnClickListener {
            startActivity(Intent(context, AddedFundList::class.java))
        }

//        cardviewMyWallet.setOnClickListener {
//            startActivity(Intent(context, AddFundActivity::class.java))
//        }



        layoutWithDrawFundReport.setOnClickListener {
            startActivity(Intent(context, MyWithDrawList::class.java))
        }
        layoutWithdrawFund.setOnClickListener{
            startActivity(Intent(context, WithDrawMoney::class.java))
        }


        cardViewMyWalletStatemtn.setOnClickListener {
            startActivity(Intent(context, AddFund2::class.java))


        }

        cardviewAddfund.setOnClickListener {
            startActivity(Intent(context, AddFundActivity::class.java))
        }

    }

}