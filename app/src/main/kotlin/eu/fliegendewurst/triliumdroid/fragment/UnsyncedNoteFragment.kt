package eu.fliegendewurst.triliumdroid.fragment

import android.content.Intent
import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.core.net.toUri
import androidx.fragment.app.Fragment
import eu.fliegendewurst.triliumdroid.R
import eu.fliegendewurst.triliumdroid.databinding.FragmentUnsyncedNoteBinding
import eu.fliegendewurst.triliumdroid.util.Preferences


class UnsyncedNoteFragment : Fragment(R.layout.fragment_unsynced_note) {
	override fun onCreateView(
		inflater: LayoutInflater,
		container: ViewGroup?,
		savedInstanceState: Bundle?
	): View {
		val binding = FragmentUnsyncedNoteBinding.inflate(inflater, container, false)

		val blobId = arguments?.getString("blobId")

		binding.buttonEnterUnsyncSession.setOnClickListener {
			val browserIntent = Intent(
				Intent.ACTION_VIEW,
				"${Preferences.hostname()}/api/sync/blobs/${blobId}".toUri()
			)
			requireActivity().startActivity(browserIntent)
		}

		return binding.root
	}
}
