package me.texels.firebaseTest.presentation.museum

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import coil.compose.AsyncImage
import me.texels.firebaseTest.data.museum.CircuitRepository

@Composable
fun CircuitDetailScreen(
    circuitId: Int,
    onBack: () -> Unit
) {

    val circuit =
        CircuitRepository.circuits
            .firstOrNull {
                it.id == circuitId
            }

    if (circuit == null) {
        return
    }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(
                MaterialTheme.colorScheme.background
            )
            .verticalScroll(
                rememberScrollState()
            )
    ) {

        TextButton(
            onClick = onBack,
            modifier = Modifier.padding(
                horizontal = 8.dp
            )
        ) {
            Text("← Voltar ao museu")
        }

        AsyncImage(
            model = circuit.image,
            contentDescription = circuit.name,

            modifier = Modifier
                .fillMaxWidth()
                .height(260.dp),

            contentScale = ContentScale.Crop
        )

        Column(
            modifier = Modifier.padding(20.dp)
        ) {

            Text(
                text = circuit.category.uppercase(),
                style = MaterialTheme.typography.labelMedium,
                color = MaterialTheme.colorScheme.primary
            )

            Spacer(
                modifier = Modifier.height(6.dp)
            )

            Text(
                text = circuit.name,
                style = MaterialTheme.typography.headlineMedium,
                fontWeight = FontWeight.Bold
            )

            Spacer(
                modifier = Modifier.height(8.dp)
            )

            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement =
                    Arrangement.SpaceBetween
            ) {

                Text(
                    text = circuit.year,
                    color =
                        MaterialTheme.colorScheme.primary
                )

                Text(
                    text = circuit.inventor,
                    color =
                        MaterialTheme.colorScheme.onSurfaceVariant
                )
            }

            MuseumSection(
                title = "História",
                text = circuit.history
            )

            MuseumSection(
                title = "Como funciona",
                text = circuit.howItWorks
            )

            Text(
                text = "Componentes",
                style = MaterialTheme.typography.titleLarge,
                fontWeight = FontWeight.Bold
            )

            Spacer(
                modifier = Modifier.height(10.dp)
            )

            circuit.components.forEach {
                Text(
                    text = "• $it",
                    modifier = Modifier.padding(
                        vertical = 3.dp
                    )
                )
            }

            Spacer(
                modifier = Modifier.height(24.dp)
            )

            Text(
                text = "Curiosidades",
                style = MaterialTheme.typography.titleLarge,
                fontWeight = FontWeight.Bold
            )

            Spacer(
                modifier = Modifier.height(10.dp)
            )

            circuit.curiosities.forEach {
                Text(
                    text = "⚡ $it",
                    modifier = Modifier.padding(
                        vertical = 4.dp
                    )
                )
            }

            Spacer(
                modifier = Modifier.height(40.dp)
            )
        }
    }
}
@Composable
private fun MuseumSection(
    title: String,
    text: String
) {

    Spacer(
        modifier = Modifier.height(28.dp)
    )

    Text(
        text = title,
        style = MaterialTheme.typography.titleLarge,
        fontWeight = FontWeight.Bold
    )

    Spacer(
        modifier = Modifier.height(10.dp)
    )

    Text(
        text = text,
        style = MaterialTheme.typography.bodyLarge,
        color = MaterialTheme.colorScheme.onSurfaceVariant
    )
}