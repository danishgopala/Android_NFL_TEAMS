package com.bignerdranch.android.nflteams

import android.os.Bundle
import android.util.Log
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.fragment.app.Fragment
import androidx.fragment.app.viewModels
import com.bignerdranch.android.nflteams.databinding.FragmentTeamDetailBinding
import com.bignerdranch.android.nflteams.databinding.FragmentTeamListBinding
private const val TAG = "TeamListFragment"
class TeamListFragment: Fragment() {
    private var _binding: FragmentTeamDetailBinding? = null
    private val binding
        get() = checkNotNull(){
            "Cannot Access Binding"
        }
    private val teamListVM: TeamListVM by viewModels()
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        Log.d(TAG, "Total Teams: ${teamListVM.teams.size}")
    }

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        _binding = FragmentTeamDetailBinding.inflate(inflater, container, false)
//        binding.teamRecyclerView.layoutManger = LinearLayoutManger(context)
        val teams = teamListVM.teams
        val adaptor = //TeamListAdaptor(teams)
        //binding.teamRecycleView.adapter = adaptor
        return null//binding.root
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}