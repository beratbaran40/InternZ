package com.example.internz.ui.theme

import InternZTheme
import androidx.annotation.DrawableRes
import androidx.annotation.StringRes
import androidx.compose.animation.animateColorAsState
import androidx.compose.animation.animateContentSize
import androidx.compose.animation.core.Spring
import androidx.compose.animation.core.spring
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Card
import androidx.compose.material3.CardColors
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.dimensionResource
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.example.internz.R
import com.example.internz.model.InternData


@Composable
fun InternScreen(InternData: InternData, modifier: Modifier = Modifier){

    var expanded by remember { mutableStateOf(false) }
    val backgroundColor by animateColorAsState(
        targetValue = if (expanded)
            MaterialTheme.colorScheme.tertiaryContainer
        else
            MaterialTheme.colorScheme.primaryContainer,)

    Card(
        modifier = modifier
        .clickable {expanded = !expanded}
        .fillMaxWidth(),
        shape = RoundedCornerShape(24.dp),
        elevation = CardDefaults.cardElevation(2.dp)) {

        Column(modifier = Modifier
            .background(backgroundColor)
            .padding(16.dp)
            .animateContentSize(animationSpec =
                spring(dampingRatio =
                    Spring.DampingRatioMediumBouncy,
                    Spring.StiffnessLow)
            )

            .background(color = backgroundColor)
        )
        {
            Column(modifier = Modifier
                .fillMaxWidth()
                .padding()
            ) {

                InternIcon(InternData.image)
                InternInformation(InternData.name, InternData.title,
                    modifier = modifier
                    .weight(1f))
            }

            if (expanded) {
                InternAbout(InternData.about,modifier = Modifier.padding(
                    start = dimensionResource(R.dimen.padding_medium),
                    end = dimensionResource(R.dimen.padding_small),
                    top = dimensionResource(R.dimen.padding_medium),
                    bottom = dimensionResource(R.dimen.padding_medium)
                ))
            }
        }
    }
}

@Composable
fun InternIcon(@DrawableRes internIcon:Int,
               modifier: Modifier = Modifier) {

    Image(modifier = Modifier
        .padding(0.dp)
        .size(330.dp)
        .clip(MaterialTheme.shapes.small),
        contentScale = ContentScale.FillBounds,
        painter = painterResource(internIcon),
        contentDescription = null)
}

@Composable
fun InternInformation(@StringRes internName: Int,
                      @StringRes internTitle: Int,
                      modifier: Modifier = Modifier){

    Column(modifier = Modifier
        .padding(
            top = 16.dp, bottom = 16.dp)) {

        Text(text = stringResource(internName),
            style = MaterialTheme.typography.headlineLarge,
        modifier = Modifier.padding(top = 0.dp, end = 16.dp)
        )

        Text(text = stringResource(internTitle),
            style = MaterialTheme.typography.bodyLarge)
    }
}

@Composable
fun InternAbout(@StringRes internAbout: Int,
                modifier: Modifier = Modifier) {

    Column(modifier = modifier) {

        Text(
            text = stringResource(R.string.about),
            style = MaterialTheme.typography.displaySmall
        )

        Text(
            text = stringResource(internAbout),
            style = MaterialTheme.typography.bodyLarge
        )
    }
}

@Preview
@Composable
fun InternZPreview(){

    val sampleIntern = InternData(name = R.string.intern1,
        title = R.string.title1,
        image = R.drawable.intern1,
        about = R.string.about1)

    InternZTheme { InternScreen(InternData = sampleIntern)

    }
}