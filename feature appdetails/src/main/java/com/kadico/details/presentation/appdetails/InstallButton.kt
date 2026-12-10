package com.kadico.details.presentation.appdetails


import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Button
import androidx.compose.material3.LinearProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.unit.dp
import com.kadico.details.R


@Composable
fun InstallButton(
    installState: InstallState,
    onClick: () -> Unit,
    modifier: Modifier = Modifier,
) {

    Button(
        onClick = onClick,
        shape = RoundedCornerShape(8.dp),
        contentPadding = PaddingValues(vertical = 12.dp),
        modifier = modifier,
    ) {
        when (installState) {

            InstallState.NotInstalled -> {
                Text(text = stringResource(R.string.install))
            }

            is InstallState.Installing -> {

                Column(
                    horizontalAlignment = Alignment.CenterHorizontally
                ) {

                    Text(
                        text = "Отменить · ${installState.progress}%"
                    )

                    Spacer(Modifier.height(6.dp))

                    LinearProgressIndicator(
                        progress = { installState.progress / 100f },
                        modifier = Modifier
                            .fillMaxWidth(0.85f)
                            .height(4.dp),
                        color = MaterialTheme.colorScheme.onPrimary,
                        trackColor = MaterialTheme.colorScheme.onPrimary
                            .copy(alpha = 0.3f)
                    )
                }
            }

            InstallState.Installed -> {
                Text(text = stringResource(R.string.installed))
            }
        }
    }
}

//@Preview
//@Composable
//private fun Preview() {
//    VKprojectTheme {
//        InstallButton(
//            onClick = {},
//            modifier = Modifier.fillMaxWidth(),
//        )
//    }
//}