package vegabobo.dsusideloader.ui.sdialogs

import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.outlined.Info
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalUriHandler
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import vegabobo.dsusideloader.R
import vegabobo.dsusideloader.ui.components.CustomBottomSheet
import vegabobo.dsusideloader.ui.components.buttons.SecondaryButton
import vegabobo.dsusideloader.ui.screen.home.HomeLinks

@Composable
fun DsuInfoSheet(
    onDismiss: () -> Unit,
) {
    val uriHandler = LocalUriHandler.current

    CustomBottomSheet(
        title = stringResource(id = R.string.what_is_dsu),
        icon = Icons.Outlined.Info,
        onDismiss = onDismiss,
    ) {
        Text(
            text = stringResource(id = R.string.what_is_dsu_description),
            textAlign = TextAlign.Justify,
        )
        Row(modifier = Modifier.padding(top = 14.dp).fillMaxWidth()) {
            Spacer(modifier = Modifier.weight(1F))
            SecondaryButton(
                text = stringResource(id = R.string.view_docs),
                onClick = { uriHandler.openUri(HomeLinks.DSU_DOCS) },
            )
            Spacer(modifier = Modifier.padding(start = 10.dp))
            SecondaryButton(
                text = stringResource(id = R.string.learn_more),
                onClick = { uriHandler.openUri(HomeLinks.DSU_LEARN_MORE) },
            )
        }
    }
}
