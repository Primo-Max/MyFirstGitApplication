@Composable
fun TodoScreen(
    userName: String,
    todos: List<Todo>,
    onBack: () -> Unit
) {
    Column(modifier = Modifier.fillMaxSize()) {

        // 🔙 BACK BUTTON (BLACK)
        Button(
            onClick = onBack,
            colors = ButtonDefaults.buttonColors(containerColor = Color.Black),
            modifier = Modifier.padding(8.dp)
        ) {
            Text("Back", color = Color.White)
        }

        Text(
            text = "$userName's Todos",
            fontSize = 20.sp,
            modifier = Modifier.padding(8.dp)
        )

        LazyColumn {
            items(todos) { todo ->
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(8.dp),
                    verticalAlignment = Alignment.CenterVertically
                ) {

                    // ✅ TODO STATUS ICON
                    Icon(
                        imageVector = if (todo.completed)
                            Icons.Default.CheckCircle
                        else
                            Icons.Default.RadioButtonUnchecked,
                        contentDescription = "Todo Status"
                    )

                    Spacer(modifier = Modifier.width(10.dp))

                    Text(todo.title)
                }
            }
        }
    }
}
