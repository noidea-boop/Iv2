package app.imageviewer.ui

import androidx.compose.foundation.background
import androidx.compose.foundation.pager.HorizontalPager
import androidx.compose.foundation.pager.rememberPagerState
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.setValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.material3.Icon
import androidx.compose.material3.SplitButtonDefaults
import androidx.compose.material3.SplitButtonLayout
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Edit
import androidx.compose.material.icons.filled.MoreVert
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.statusBarsPadding
import androidx.compose.foundation.layout.size
import androidx.compose.ui.unit.dp
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.Modifier
import androidx.compose.ui.Alignment
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.graphics.Color
import coil3.compose.AsyncImage
import app.imageviewer.data.Images
import app.imageviewer.data.Query
import net.engawapg.lib.zoomable.rememberZoomState
import net.engawapg.lib.zoomable.zoomable

@Composable
fun Fullscreen(
	imageId: Long,
	folderId: Long
) {
	val context = LocalContext.current
	var images by remember { mutableStateOf<List<Images>>(emptyList()) }
	
	LaunchedEffect(Unit) {
		images = Query(context).getImages(folderId)
	}
	
	var isToolbarVisible by remember { mutableStateOf(true) }
	
	Box{
		if(images.isNotEmpty()) {
			val startingIndex = images.indexOfFirst { it.id == imageId }
	        val pagerState = rememberPagerState( initialPage = if (startingIndex == -1) 0 else startingIndex ) {
	            images.size
	        }
	        
	        HorizontalPager(state = pagerState) { page ->
	        	val item = images[page]
	        	val zoomState = rememberZoomState(maxScale = 15f)
	        	var wasZoomed by remember { mutableStateOf(false) }
	        	
	        	LaunchedEffect(zoomState.scale) {
    	            if(zoomState.scale > 1.0f) {
    	            	isToolbarVisible = false
    	            	wasZoomed = true
    	            } else if(zoomState.scale <= 1.0f && wasZoomed) {
    	            	isToolbarVisible = true
    	            	wasZoomed = false
    	            }
    	        }
    	        
                AsyncImage(
                    model = item.uri,
                    contentDescription = null,
                    modifier = Modifier
                        .fillMaxSize()
                        .zoomable(zoomState = zoomState, onTap = { isToolbarVisible = !isToolbarVisible} ),
                    contentScale = ContentScale.Fit
                )
	        }
			if(isToolbarVisible) {
				SplitButtonLayout(
					modifier = Modifier
						.align(Alignment.TopEnd)
						.statusBarsPadding()
						.padding(8.dp),
					leadingButton = {
						SplitButtonDefaults.TonalLeadingButton(onClick = {}) {
							Icon(
								imageVector = Icons.Filled.Edit,
								contentDescription = "Edit",
								modifier = Modifier.size(SplitButtonDefaults.LeadingIconSize)
							)
						}
					},
					trailingButton = {
						SplitButtonDefaults.TonalTrailingButton(
							checked = false,
							onCheckedChange = {}
						) {
							Icon(
								imageVector = Icons.Filled.MoreVert,
								contentDescription = "Menu",
								modifier = Modifier.size(SplitButtonDefaults.TrailingIconSize)
							)
						}
					}
				)
			}
		}
	}
}