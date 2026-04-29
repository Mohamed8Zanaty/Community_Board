package com.example.communityboard.ui.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.SegmentedButtonDefaults.Icon
import androidx.compose.material3.SnackbarHost
import androidx.compose.material3.SnackbarHostState
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.communityboard.R
import com.example.communityboard.ui.state.PostDetailsOperation
import com.example.communityboard.ui.state.PostDetailsState

@Composable
fun PostDetailsScreen(
    modifier: Modifier = Modifier,
    title: String,
    body: String,
    state: PostDetailsState,
    onClick: () -> Unit,
    checkIfSaved : () -> Unit
) {
    val snackbarHostState = remember { SnackbarHostState() }
    LaunchedEffect(state) {
        if (state is PostDetailsState.Error) {
            snackbarHostState.showSnackbar(state.message ?: "Something Went Wrong... Try again!")
        }
    }
    LaunchedEffect(Unit) {
        checkIfSaved()
    }
    Scaffold(
        modifier = modifier,
        snackbarHost = { SnackbarHost(snackbarHostState) }
    ) { innerPadding ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(innerPadding)
        ) {
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(24.dp)
                    .background(
                        color = Color(0xFFFFFBF0), // soft blue

                    )
                    .border(
                        width = 1.5.dp,
                        color = Color(0xFFFFE9A0),
                    ),
                contentAlignment = Alignment.Center
            ) {
                Text(
                    modifier = Modifier.padding(8.dp),
                    text = title,
                    textAlign = TextAlign.Center,
                    fontSize = 20.sp,
                    fontWeight = FontWeight.Bold
                )
            }
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 24.dp)
                    .background(
                        color = Color(0xFFFFFBF0), // soft blue
                        shape = RoundedCornerShape(12.dp)
                    )
                    .border(
                        width = 1.5.dp,
                        color = Color(0xFFFFE9A0),
                        shape = RoundedCornerShape(12.dp)
                    ),
                contentAlignment = Alignment.Center
            ) {
                Text(
                    modifier = Modifier.padding(8.dp),
                    text = body,
                    textAlign = TextAlign.Justify,
                    fontSize = 16.sp,
                )
            }

            Spacer(modifier = Modifier.weight(1f))

            when (state) {
                is PostDetailsState.Loading -> {
                    Button(
                        onClick = {},
                        enabled = false,
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(horizontal = 24.dp),
                        shape = RoundedCornerShape(50.dp),
                        colors = ButtonDefaults.buttonColors(
                            disabledContainerColor = if (state.op == PostDetailsOperation.SAVE) Color(0xFFE1F5EE) else Color(0xFF0F6E56),
                            disabledContentColor = if (state.op == PostDetailsOperation.SAVE) Color(0xFF085041) else Color(0xFFE1F5EE)
                        )
                    ) {
                        CircularProgressIndicator(
                            modifier = Modifier.size(20.dp),
                            color = Color.White,
                            strokeWidth = 2.dp
                        )
                        Spacer(modifier = Modifier.width(8.dp))
                        Text("Loading...")
                    }
                }

                is PostDetailsState.Success,
                is PostDetailsState.Error,
                is PostDetailsState.Idle -> {
                    val isSave = (state is PostDetailsState.Idle) || (state as? PostDetailsState.Success)?.op == PostDetailsOperation.SAVE

                    Button(
                        onClick = onClick,
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(horizontal = 24.dp),
                        shape = RoundedCornerShape(50.dp),
                        colors = ButtonDefaults.buttonColors(
                            containerColor = if (isSave) Color(0xFFE1F5EE) else Color(0xFF0F6E56),
                            contentColor   = if (isSave) Color(0xFF085041) else Color(0xFFE1F5EE)

                        )
                    ) {
                        Icon(
                            painter = painterResource(R.drawable.saved),
                            contentDescription = null,
                            modifier = Modifier.size(18.dp)
                        )
                        Spacer(modifier = Modifier.width(8.dp))
                        Text(text = if (isSave) "Save Post" else "UnSave Post")
                    }
                }
            }
        }
    }
}

@Preview
@Composable
private fun PostDetailsPreview() {
    PostDetailsScreen(
        title = "Hi there",
        body = "My name is mohamed, I am CS student at Ain Shams, I love playing chess.",
        state = PostDetailsState.Loading(PostDetailsOperation.SAVE),
        onClick = {},
        checkIfSaved = {}
    )
}