package com.bhojon.jetpackstructures.View



import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.aspectRatio
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.heightIn
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.statusBarsPadding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.layout.wrapContentSize
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.foundation.lazy.grid.items
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.AlertDialog
import androidx.compose.material.Button
import androidx.compose.material.Checkbox
import androidx.compose.material.CheckboxDefaults
import androidx.compose.material.CircularProgressIndicator
import androidx.compose.material.DropdownMenu
import androidx.compose.material.DropdownMenuItem
import androidx.compose.material.Icon
import androidx.compose.material.IconButton
import androidx.compose.material.OutlinedTextField
import androidx.compose.material.RadioButton
import androidx.compose.material.RadioButtonDefaults
import androidx.compose.material.ScrollableTabRow
import androidx.compose.material.Slider
import androidx.compose.material.SliderDefaults
import androidx.compose.material.Switch
import androidx.compose.material.SwitchDefaults
import androidx.compose.material.Tab
import androidx.compose.material.TabRow
import androidx.compose.material.TextButton
import androidx.compose.material.TextField
import androidx.compose.material.TextFieldDefaults
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowBack
import androidx.compose.material.icons.filled.ArrowDropDown
import androidx.compose.material.icons.filled.ArrowForward
import androidx.compose.material.icons.filled.Close
import androidx.compose.material.icons.filled.MoreVert
import androidx.compose.material.icons.filled.Search
import androidx.compose.material3.BottomAppBar
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.DropdownMenuItem
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.FloatingActionButton
import androidx.compose.material3.LinearProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.material3.rememberTopAppBarState
import androidx.compose.runtime.Composable
import androidx.compose.runtime.SideEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.shadow
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.luminance
import androidx.compose.ui.input.nestedscroll.nestedScroll
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp
import androidx.navigation.NavController
import com.bhojon.jetpackstructures.ui.theme.Purple40
import com.bhojon.jetpackstructures.ui.theme.White
import com.google.accompanist.systemuicontroller.rememberSystemUiController

// NOTE: NavController is usually provided by a navigation library,
// for a Preview/example, we'll use a mock or rememberNavController.

/**
 * Main composable function that demonstrates the Scaffold layout with all its parts.
 */
@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun LayoutWidgets(navController: NavController, openDrawer: () -> Unit) {
    // 1. Setup Scroll Behavior for the Top Bar (optional, for collapsing/scrolling)
    val scrollBehavior = TopAppBarDefaults.pinnedScrollBehavior(rememberTopAppBarState())
    val scrollState = rememberScrollState() // scroll state
    var checked by remember { mutableStateOf(false) }
    var isChecked by remember { mutableStateOf(false) }

    var text by remember { mutableStateOf("") }
    var isError by remember { mutableStateOf(false) }


    val systemUiController = rememberSystemUiController()
    val statusBarColor = MaterialTheme.colorScheme.primary
    val useDarkIcons = statusBarColor.luminance() > 0.5


    val tabs = listOf("Tab 1", "Tab 2", "Tab 3")
    val tabs2 = listOf("Tab 1", "Tab 2", "Tab 3", "Tab 4", "Tab 5")
    var selectedTab by remember { mutableStateOf(0) }
    var selectedTab2 by remember { mutableStateOf(0) }


    var showDialog by remember { mutableStateOf(false) }


    val fruits = listOf("Apple", "Banana", "Cherry", "Mango")

    SideEffect {
        systemUiController.setStatusBarColor(
            color = statusBarColor,
            darkIcons = useDarkIcons
        )
    }

    // 2. Scaffold setup
    Scaffold(
        // Apply nestedScroll to allow the TopAppBar to react to scroll events
        modifier = Modifier.nestedScroll(scrollBehavior.nestedScrollConnection),


        // 3. Top App Bar (standard size)
//        topBar = {
//            TopAppBar(
//                modifier = Modifier.statusBarsPadding(), // Add this!
//                title = {
//                    Text(
//                        "Centered Top App Bar",
//                        maxLines = 1,
//                        overflow = TextOverflow.Ellipsis
//                    )
//                },
//                navigationIcon = {
//                    IconButton(onClick = { navController.popBackStack() }) {
//                        Icon(
//                            imageVector = Icons.AutoMirrored.Filled.ArrowBack,
//                            contentDescription = "Back"
//                        )
//                    }
//                },
//                actions = {
//                    IconButton(onClick = { /* do something */ }) {
//                        Icon(
//                            imageVector = Icons.Filled.Menu,
//                            contentDescription = "Menu"
//                        )
//                    }
//                },
//                colors = TopAppBarDefaults.topAppBarColors(
//                    containerColor = MaterialTheme.colorScheme.primaryContainer,
//                    titleContentColor = MaterialTheme.colorScheme.primary,
//                    navigationIconContentColor = MaterialTheme.colorScheme.primary,
//                    actionIconContentColor = MaterialTheme.colorScheme.primary
//                ),
////                scrollBehavior = scrollBehavior
//            )
//        },

        topBar = {
            CustomAppBar(
                title = "Centered Top App Bar",
                onBackClick = {
                    navController.popBackStack()
                },
                onSearchClick = {},
                onMoreClick = {},
                backgroundColor = Purple40,
                contentColor = White,
                elevation = 4.dp,
                height = 65.dp,
                modifier = Modifier.statusBarsPadding()
            )
        },
        // 4. Bottom App Bar
//        bottomBar = {
//            BottomAppBar {
//                Text("Bottom Bar", modifier = Modifier.padding(horizontal = 10.dp))
//            }
//        },

        // 5. Floating Action Button
        floatingActionButton = {
            FloatingActionButton(onClick = { /* Handle FAB click */ }) {
                Text("+")
            }
        },

        // 6. Main Content Area
        content = { paddingValues ->
            // The paddingValues parameter is CRUCIAL. It tells us the height
            // of the top and bottom bars, so content doesn't get covered.

            Column(
                modifier = Modifier
                    .fillMaxSize()
                    .verticalScroll(scrollState)
                    .padding(paddingValues)
            ) {
                Text("Hello, Scaffold!", modifier = Modifier.padding(16.dp))
                Spacer(modifier = Modifier.height(16.dp))
                Text("This is your main content area")
                Spacer(modifier = Modifier.height(16.dp))
                // Add more content to ensure the layout is visible
                repeat(5) {
                    Text("List Item $it", modifier = Modifier.padding(horizontal = 16.dp, vertical = 4.dp))
                }
                TextField(
                    value = "text",
                    onValueChange = {
                        text = it
                        isError = it.length < 3 // simple validation
                    },
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(16.dp)
                        .heightIn(min = 56.dp)
                        .border(
                            width = 1.dp,
                            color = if (isError) Color.Red else Color.Gray,
                            shape = RoundedCornerShape(12.dp)
                        ),
                    placeholder = { Text("Enter text") },
                    leadingIcon = {
                        Icon(Icons.Default.Search, contentDescription = "Search Icon")
                    },
                    trailingIcon = {
                        if (text.isNotEmpty()) {
                            IconButton(onClick = { text = "" }) {
                                Icon(Icons.Default.Close, contentDescription = "Clear text")
                            }
                        }
                    },
                    singleLine = true,
                    colors = TextFieldDefaults.textFieldColors(
                        backgroundColor = Color.Transparent, // keep transparent since border is custom
                        focusedIndicatorColor = Color.Transparent,
                        unfocusedIndicatorColor = Color.Transparent,
                        errorIndicatorColor = Color.Transparent,
                        cursorColor = Color.Blue,
                        textColor = Color.Black,
                    )
                )
                OutlinedTextField(
                    value = text,
                    onValueChange = {
                        text = it
                        isError = it.length < 3 // simple validation
                    },
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(16.dp)
                        .heightIn(min = 56.dp),
                    placeholder = { Text("Enter text") },
                    leadingIcon = {
                        Icon(Icons.Default.Search, contentDescription = "Search Icon")
                    },
                    trailingIcon = {
                        if (text.isNotEmpty()) {
                            IconButton(onClick = { text = "" }) {
                                Icon(Icons.Default.Close, contentDescription = "Clear text")
                            }
                        }
                    },
                    singleLine = true,
                    isError = isError,
                    shape = RoundedCornerShape(12.dp),
                    colors = TextFieldDefaults.outlinedTextFieldColors(
                        focusedBorderColor = Color.Blue,
                        unfocusedBorderColor = Color.Gray,
                        errorBorderColor = Color.Red,
                        cursorColor = Color.Black,
                        focusedLabelColor = Color.Blue,
                        unfocusedLabelColor = Color.Gray,
                    )
                )

                if (isError) {
                    Text(
                        text = "Minimum 3 characters required",
                        color = Color.Red,
                        style = MaterialTheme.typography.bodySmall,
                        modifier = Modifier.padding(start = 16.dp, top = 4.dp)
                    )
                }

                Row(
                    verticalAlignment = Alignment.CenterVertically,
                    modifier = Modifier.padding(16.dp)
                ) {
                    Checkbox(
                        checked = checked,
                        onCheckedChange = { checked = it },
                        colors = CheckboxDefaults.colors(
                            checkedColor = Color.Blue,
                            uncheckedColor = Color.Gray,
                            checkmarkColor = Color.White
                        )
                    )
                    Spacer(modifier = Modifier.width(8.dp))
                    Text(text = "Accept Terms and Conditions")
                }

                Row(
                    verticalAlignment = Alignment.CenterVertically,
                    modifier = Modifier.padding(16.dp)
                ) {
                    Switch(
                        checked = isChecked,
                        onCheckedChange = { isChecked = it },
                        colors = SwitchDefaults.colors(
                            checkedThumbColor = Color.White,
                            checkedTrackColor = Color.Green,
                            uncheckedThumbColor = Color.White,
                            uncheckedTrackColor = Color.Gray
                        )
                    )
                    Spacer(modifier = Modifier.width(8.dp))
                    Text(text = if (isChecked) "Switch is ON" else "Switch is OFF")
                }

                RadioButtonExample()
                SliderExample()
                BasicCardExample()
                ClickableSurfaceExample()
                StyledCircularProgressExample()
                StyledLinearProgressExample()

                DynamicDropdownMenu(items = fruits)

                Button(onClick = {
                    showDialog = true
                }) {
                    Text("alterDialog")
                }

                FruitGrid()


                if (showDialog) {
                    AlertDialog(
                        onDismissRequest = { showDialog = false },
                        title = { Text("Alert") },
                        text = { Text("This is an AlertDialog triggered on button click!") },
                        confirmButton = {
                            TextButton(onClick = { showDialog = false }) {
                                Text("OK")
                            }
                        },
                        dismissButton = {
                            TextButton(onClick = { showDialog = false }) {
                                Text("Cancel")
                            }
                        }
                    )
                }


                // TabRow
                TabRow(selectedTabIndex = selectedTab) {
                    tabs.forEachIndexed { index, title ->
                        Tab(
                            selected = selectedTab == index,
                            onClick = { selectedTab = index },
                            text = { Text(title) }
                        )
                    }
                }
                // Content for selected tab
                Box(modifier = Modifier
                    .fillMaxSize()
                    .padding(16.dp)) {

                    when (selectedTab) {
                        0 -> Text("Content for Tab 1")
                        1 -> Text("Content for Tab 2")
                        2 -> Text("Content for Tab 3")
                    }
                }



                // ScrollableTabRow
                ScrollableTabRow(
                    selectedTabIndex = selectedTab2,
                    edgePadding = 16.dp
                ) {
                    tabs2.forEachIndexed { index, title ->
                        Tab(
                            selected = selectedTab2 == index,
                            onClick = { selectedTab2 = index },
                            text = { Text(title) }
                        )
                    }
                }

                // Content for selected tab
                Box(
                    modifier = Modifier
                        .fillMaxSize()
                        .padding(16.dp)
                ) {
                    when (selectedTab2) {
                        0 -> Text("Content for Tab 1")
                        1 -> Text("Content for Tab 2")
                        2 -> Text("Content for Tab 3")
                        3 -> Text("Content for Tab 4")
                        4 -> Text("Content for Tab 5")
                    }
                }
            }
        }
    )
}

@Composable
fun MyAlertDialog(showDialog: Boolean, onDismiss: () -> Unit, onConfirm: () -> Unit) {
    if (showDialog) {
        AlertDialog(
            onDismissRequest = { onDismiss() },
            title = { Text("Delete Item") },
            text = { Text("Are you sure you want to delete this item?") },
            confirmButton = {
                TextButton(onClick = { onConfirm() }) {
                    Text("Yes")
                }
            },
            dismissButton = {
                TextButton(onClick = { onDismiss() }) {
                    Text("No")
                }
            }
        )
    }
}

@Composable
fun FruitGrid() {
    val fruits = listOf(
        "Apple", "Banana", "Cherry", "Mango", "Orange", "Grapes", "Pineapple"
    )

    LazyVerticalGrid(
        userScrollEnabled = false, // disable grid scrolling
        columns = GridCells.Fixed(2),
        modifier = Modifier
            .fillMaxWidth()
            .heightIn(max = 600.dp) // <-- restrict height so Column can scroll
            .padding(16.dp),
        contentPadding = PaddingValues(8.dp),
        verticalArrangement = Arrangement.spacedBy(16.dp),
        horizontalArrangement = Arrangement.spacedBy(16.dp)
    ) {
        items(fruits) { fruit ->
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .aspectRatio(1f)
                    .background(Color.Magenta),
                contentAlignment = Alignment.Center
            ) {
                Text(fruit, color = Color.White)
            }
        }
    }
}



@Composable
fun DynamicDropdownMenu(
    items: List<String>,
    modifier: Modifier = Modifier,
    hint: String = "Select an option"
) {
    var expanded by remember { mutableStateOf(false) }
    var selectedItem by remember { mutableStateOf<String?>(null) }

    Box(modifier = modifier) {
        OutlinedButton(
            onClick = { expanded = true },
            modifier = Modifier.fillMaxWidth(),
            contentPadding = PaddingValues(horizontal = 16.dp, vertical = 12.dp)
        ) {
            Text(
                text = selectedItem ?: hint,
                modifier = Modifier.weight(1f)
            )
            Icon(
                imageVector = if (expanded) Icons.Default.ArrowDropDown else Icons.Default.ArrowDropDown,
                contentDescription = "Dropdown Arrow"
            )
        }

        DropdownMenu(
            expanded = expanded,
            onDismissRequest = { expanded = false },
            modifier = Modifier.fillMaxWidth()
        ) {
            items.forEach { item ->
                DropdownMenuItem(
                    text = { Text(item) },
                    onClick = {
                        selectedItem = item
                        expanded = false
                    }
                )
            }
        }
    }
}



@Composable
fun StyledLinearProgressExample() {
    LinearProgressIndicator(
        modifier = Modifier
            .fillMaxWidth()
            .height(8.dp)
            .padding(horizontal = 16.dp),
        color = Color(0xFF6200EE),       // Active bar color
        trackColor = Color(0xFFE0E0E0)   // Background track color
    )
}


@Composable
fun StyledCircularProgressExample() {
    CircularProgressIndicator(
        modifier = Modifier.size(60.dp),
        color = Color(0xFF6200EE), // custom color
        strokeWidth = 6.dp
    )
}


@Composable
fun ClickableSurfaceExample() {
    Surface(
        modifier = Modifier
            .fillMaxWidth()
            .padding(16.dp)
            .clickable { /* Handle click */ },
        color = Color(0xFF03DAC5),
        contentColor = Color.Black,
        shape = RoundedCornerShape(12.dp),
        shadowElevation = 4.dp
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(16.dp),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.SpaceBetween
        ) {
            Text("Clickable Surface")
            Icon(Icons.Default.ArrowForward, contentDescription = "Go")
        }
    }
}


@Composable
fun RadioButtonExample() {
    val options = listOf("Option 1", "Option 2", "Option 3")
    var selectedOption by remember { mutableStateOf(options[0]) }

    Column(modifier = Modifier.padding(16.dp)) {
        options.forEach { option ->
            Row(
                verticalAlignment = Alignment.CenterVertically,
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(vertical = 4.dp)
                    .clickable { selectedOption = option } // make entire row clickable
            ) {
                RadioButton(
                    selected = (option == selectedOption),
                    onClick = { selectedOption = option },
                    colors = RadioButtonDefaults.colors(
                        selectedColor = Color.Blue,
                        unselectedColor = Color.Gray
                    )
                )
                Spacer(modifier = Modifier.width(8.dp))
                Text(text = option)
            }
        }

        Spacer(modifier = Modifier.height(16.dp))
        Text("Selected: $selectedOption")
    }
}

@Composable
fun BasicCardExample() {
    Card(
        modifier = Modifier
            .fillMaxWidth()
            .padding(16.dp),
        elevation = CardDefaults.cardElevation(defaultElevation = 6.dp)
    ) {
        Column(modifier = Modifier.padding(16.dp)) {
            Text(text = "Welcome to Jetpack Compose!", style = MaterialTheme.typography.titleMedium)
            Text(
                text = "Cards are used to group related content together.",
                style = MaterialTheme.typography.bodyMedium
            )
        }
    }
}


@Composable
fun SliderExample() {
    var sliderPosition by remember { mutableStateOf(0f) }

    Column(
        modifier = Modifier
            .fillMaxWidth()
            .padding(16.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Text(text = "Value: ${sliderPosition.toInt()}", style = MaterialTheme.typography.bodyLarge)

        Slider(
            value = sliderPosition,
            onValueChange = { sliderPosition = it },
            valueRange = 0f..100f, // Range from 0 to 100
//            steps = 4, // Optional: adds 5 total tick marks (0, 25, 50, 75, 100)
            colors = SliderDefaults.colors(
                thumbColor = Color.Blue,
                activeTrackColor = Color.Blue,
                inactiveTrackColor = Color.Gray
            ),
            modifier = Modifier.padding(horizontal = 16.dp)
        )
    }
}



@Composable
fun CustomAppBar(
    title: String,
    onBackClick: () -> Unit,
    onSearchClick: () -> Unit = {},
    onMoreClick: () -> Unit = {},
    backgroundColor: Color = Color(0xFF6200EE),
    contentColor: Color = Color.White,
    elevation: Dp = 4.dp,
    height: Dp = 56.dp,
    modifier: Modifier = Modifier
) {
    Box(
        modifier = modifier
            .fillMaxWidth()
            .height(height)
            .shadow(elevation) // elevation
            .background(backgroundColor)
            .statusBarsPadding() // optional for status bar
    ) {
        // Title in the center
        Text(
            text = title,
            color = contentColor,
            style = MaterialTheme.typography.titleLarge,
            modifier = Modifier.align(Alignment.Center)
        )

        // Back button
        IconButton(
            onClick = onBackClick,
            modifier = Modifier.align(Alignment.CenterStart)
        ) {
            Icon(
                imageVector = Icons.Default.ArrowBack,
                contentDescription = "Back",
                tint = contentColor
            )
        }

        // Actions on the right
        Row(
            modifier = Modifier.align(Alignment.CenterEnd)
        ) {
            IconButton(onClick = onSearchClick) {
                Icon(
                    imageVector = Icons.Default.Search,
                    contentDescription = "Search",
                    tint = contentColor
                )
            }
            IconButton(onClick = onMoreClick) {
                Icon(
                    imageVector = Icons.Default.MoreVert,
                    contentDescription = "More",
                    tint = contentColor
                )
            }
        }
    }
}







