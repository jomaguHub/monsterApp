package com.example.monstersapp

import android.annotation.SuppressLint
import android.content.Context
import android.content.res.ColorStateList
import android.graphics.Color
import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ImageView
import androidx.databinding.DataBindingUtil
import androidx.fragment.app.Fragment
import androidx.fragment.app.viewModels
import com.example.monstersapp.adapter.MarginItemDecoration
import com.example.monstersapp.adapter.MonstersCondensedAdapter
import com.example.monstersapp.adapter.OnItemClickListener
import com.example.monstersapp.extension.dp
import com.example.monstersapp.model.BattleResponse
import com.example.monstersapp.model.Monster
import com.example.monstersapp.viewmodel.MonstersViewModel
import com.bumptech.glide.Glide
import com.bumptech.glide.load.resource.bitmap.CenterCrop
import com.bumptech.glide.load.resource.bitmap.RoundedCorners
import com.bumptech.glide.request.RequestOptions
import com.example.monstersapp.databinding.FragmentMonstersBinding
import dagger.hilt.android.AndroidEntryPoint
import javax.inject.Inject

/**
 * A simple [Fragment] subclass as the default destination in the navigation.
 */
@AndroidEntryPoint
class MonstersFragment : Fragment() {

    private var _binding: FragmentMonstersBinding? = null

    // This property is only valid between onCreateView and
    // onDestroyView.
    private val binding get() = _binding!!
    private val monstersViewModel: MonstersViewModel by viewModels()

    @Inject
    lateinit var adapter: MonstersCondensedAdapter

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        _binding = DataBindingUtil.inflate(inflater, R.layout.fragment_monsters, container, false)
        binding.lifecycleOwner = this
        return binding.root
    }

    @SuppressLint("CheckResult")
    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        val requestOptions =
            RequestOptions().apply { transform(CenterCrop(), RoundedCorners(7)) }

        adapter.apply {
            onItemClickListener = object : OnItemClickListener {
                override fun onItemClick(item: Monster?) {
                    if (item == monstersViewModel.playerMonster.value) {
                        monstersViewModel.playerMonster.value = null
                        monstersViewModel.attackerMonster.value = null
                        resetSelectedItem()
                    } else {
                        setButtonStartStyle()
                        monstersViewModel.playerMonster.value = item
                        monstersViewModel.getComputerMonster()
                        setMonsterImage(requireContext(), requestOptions, binding.myMonster.ivMonster, item)
                    }
                }
            }
        }

        monstersViewModel.monsters.observe(viewLifecycleOwner) {
            adapter.submitList(it)
        }

        monstersViewModel.attackerMonster.observe(viewLifecycleOwner) {
            setMonsterImage(requireContext(), requestOptions, binding.enemyMonster.ivMonster , it)
        }

        binding.viewModel = monstersViewModel
        binding.recyclerviewMonsters.adapter = adapter
        binding.recyclerviewMonsters.addItemDecoration(
            MarginItemDecoration(resources.getDimensionPixelSize(R.dimen.monster_condensed_card_elevation) + 16.dp)
        )
        setButtonListener()
    }

    private fun setButtonListener(){
        binding.buttonStartBattle.setOnClickListener {
            if(monstersViewModel.playerMonster.value != null &&
                monstersViewModel.attackerMonster.value != null){
                setBattleMonster()
            }
        }
    }

    private fun setBattleMonster() {
        monstersViewModel.startBattle().observe(viewLifecycleOwner){
            setButtonWinnerStyle(it)
        }
    }

    private fun setButtonWinnerStyle(response: BattleResponse){
        binding.buttonStartBattle.text = when(response.tie){
            true -> getString(R.string.tie_monster)
            else -> getString(R.string.winner_monster, response.winner.name)
        }
        binding.buttonStartBattle.backgroundTintList = ColorStateList.valueOf(Color.parseColor("#E1F8FF"))
        binding.buttonStartBattle.setTextColor(Color.parseColor("#000000"))
    }

    private fun setButtonStartStyle(){
        binding.buttonStartBattle.text = getString(R.string.start_battle)
        binding.buttonStartBattle.backgroundTintList = ColorStateList.valueOf(Color.parseColor("#10782E"))
        binding.buttonStartBattle.setTextColor(Color.parseColor("#FFFFFF"))
    }

    fun setMonsterImage(context: Context, requestOptions: RequestOptions, imageView: ImageView, item: Monster?){
        Glide.with(context)
            .load(item?.imageUrl)
            .apply(requestOptions)
            .into(imageView)
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}