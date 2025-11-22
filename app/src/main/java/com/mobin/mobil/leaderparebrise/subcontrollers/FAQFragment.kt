package com.mobin.mobil.leaderparebrise.subcontrollers


import android.os.Bundle
import androidx.fragment.app.Fragment
import android.util.Log
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Toast
import com.leaderparebrise.R
import com.leaderparebrise.databinding.FragmentFaqBinding
import com.mobin.mobil.leaderparebrise.adapters.BaseRecyclerAdaper
import com.mobin.mobil.leaderparebrise.adapters.FAQAdapter1
import com.mobin.mobil.leaderparebrise.adapters.GeneralViewHolder
import com.mobin.mobil.leaderparebrise.api.APIMobil
import com.mobin.mobil.leaderparebrise.interfaces.OnAnswersListener
import com.mobin.mobil.leaderparebrise.interfaces.OnFAQsListingListener
import com.mobin.mobil.leaderparebrise.model.Answer
import com.mobin.mobil.leaderparebrise.model.Question
import com.mobin.mobil.leaderparebrise.utils.SLeekUI


/**
 * A simple [Fragment] subclass.
 * Use the [FAQFragment.newInstance] factory method to
 * create an instance of this fragment.
 */
class FAQFragment : BaseFragment(), OnFAQsListingListener, BaseRecyclerAdaper.OnListClickListener {

    private var _binding: FragmentFaqBinding? = null
    private val binding get() = _binding!!

    override fun onItemClick(generalViewHolder: GeneralViewHolder?, position: Int) {


        idStep = when (step) {
            2 -> 59
            3 -> 60
            4 -> 61
            5 -> 62
            else -> questions!![position].parentID
        }


        APIMobil.getAnswers(idStep, object : OnAnswersListener {
            override fun onListingFailed(error: String) {

                step = -1
            }

            override fun onAnswersReceived(answers: MutableList<Answer>) {

                step = -1

                if (answers.size > 0) {
                    questions!![expandedPosition].answer.answer = ""
                    questions!![position].answer = answers[0]
                    adapter?.notifyItemChanged(expandedPosition)
                    expandedPosition = position
                    adapter?.notifyItemChanged(position)

                } else {
                    Toast.makeText(context, "No Answer Found", Toast.LENGTH_SHORT).show()
                }
            }
        })
    }

    override fun onItemLongClick(position: Int): Boolean {
        TODO("not implemented") //To change body of created functions use File | Settings | File Templates.
    }

    private var step = -1
    private var idStep = -1
    private var expandedPosition = 0
    private var adapter: FAQAdapter1? = null
    private var questions: MutableList<Question>? = null

    override fun update(data: Bundle) {
        getMainActivity().binding.pager.currentItem = 2
        step = data.getInt("step")
        getFAQs()
    }

    override fun onListingReceived(questions: MutableList<Question>) {
        adapter = FAQAdapter1(questions)
        /*rv.adapter = adapter
        this.questions = questions
        adapter?.setOnItemClickListener(this)*/
    }


    override fun onListingFailed(error: String) {
        Log.e("FAQApiError", error)
    }


    override fun onCreateView(inflater: LayoutInflater, container: ViewGroup?,
                              savedInstanceState: Bundle?): View? {
        _binding = FragmentFaqBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        SLeekUI.initRecyclerView(activity,binding.rv, true)
        getFAQs()
    }

    private fun getFAQs() {
        APIMobil.getFAQs(this)
    }

    companion object {
        // TODO: Rename parameter arguments, choose names that match
        // the fragment initialization parameters, e.g. ARG_ITEM_NUMBER

        /**
         * Use this factory method to create a new instance of
         * this fragment using the provided parameters.

         * @return A new instance of fragment FAQFragments.
         */
        // TODO: Rename and change types and number of parameters
        fun newInstance(): FAQFragment {
            val fragment = FAQFragment()
//            val args = Bundle()
//            args.putString(ARG_PARAM1, param1)
//            args.putString(ARG_PARAM2, param2)
//            fragment.arguments = args
            return fragment
        }
    }

}// Required empty public constructor
