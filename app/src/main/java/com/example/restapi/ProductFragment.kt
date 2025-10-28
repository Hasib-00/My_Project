package com.example.restapi
import android.os.Bundle
import android.view.*
import androidx.fragment.app.Fragment
import androidx.lifecycle.ViewModelProvider
import androidx.recyclerview.widget.LinearLayoutManager
import com.example.restapi.databinding.FragmentProductBinding

class ProductFragment : Fragment() {
    private lateinit var b: FragmentProductBinding
    private lateinit var vm: ProductViewModel
    private lateinit var ad: ProductAdapter

    override fun onCreateView(i: LayoutInflater, c: ViewGroup?, s: Bundle?): View {
        b = FragmentProductBinding.inflate(i, c, false)
        vm = ViewModelProvider(this)[ProductViewModel::class.java]
        ad = ProductAdapter(emptyList())
        b.productRv.layoutManager = LinearLayoutManager(requireContext())
        b.productRv.adapter = ad
        vm.products.observe(viewLifecycleOwner) { ad.setProducts(it) }
        return b.root
    }
}
