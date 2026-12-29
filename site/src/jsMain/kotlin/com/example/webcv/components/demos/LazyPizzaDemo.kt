package com.example.webcv.components.demos

import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import com.example.webcv.components.Btn
import com.example.webcv.components.image
import org.jetbrains.compose.web.dom.B
import org.jetbrains.compose.web.dom.Div
import org.jetbrains.compose.web.dom.I
import org.jetbrains.compose.web.dom.Img
import org.jetbrains.compose.web.dom.P
import org.jetbrains.compose.web.dom.Small
import org.jetbrains.compose.web.dom.Span
import org.jetbrains.compose.web.dom.Text

private const val MAX_TOPPING = 3
private const val FIRST_ORDER = 1041

private enum class Category(val label: String, val title: String) {
    Pizza("Pizza", "Pizza"), Drink("Drink", "Drinks"), Sauce("Sauce", "Sauces")
}

/** Prices are in cents. A dish has a photo, or a [swatch] standing in for one. */
private enum class Dish(
    val category: Category, val label: String, val description: String, val price: Int,
    val photo: String? = null, val swatch: String = "",
) {
    Margherita(Category.Pizza, "Margherita", "Tomato sauce, mozzarella, fresh basil, olive oil", 899, "pizza-margherita.jpg"),
    Bbq(Category.Pizza, "BBQ Chicken", "BBQ sauce, mozzarella, grilled chicken, onion, corn", 1149, "pizza-bbq.jpg"),
    Meat(Category.Pizza, "Meat Lovers", "Tomato sauce, mozzarella, pepperoni, ham, bacon, sausage", 1249, "pizza-meat.jpg"),
    Juice(Category.Drink, "Orange Juice", "Freshly squeezed", 199, swatch = "radial-gradient(circle at 40% 35%, #FFD36B, #F59E0B)"),
    Cheese(Category.Sauce, "Cheese", "Dipping sauce", 89, swatch = "radial-gradient(circle at 40% 35%, #FFE08A, #E8B21E)"),
}

private enum class Topping(val label: String, val price: Int, val color: String) {
    Olives("Olives", 50, "#2B2B2B"), Pepperoni("Pepperoni", 100, "#C8432B"), Bacon("Bacon", 100, "#E59A82"),
    Basil("Basil", 50, "#3F8F3A"), Onion("Onion", 50, "#D9B8D6"), Chili("Chili peppers", 50, "#D62F2F"),
}

/** What is being ordered. Two lines with the same dish and toppings are one line with a higher count. */
private data class Choice(val dish: Dish, val toppings: Map<Topping, Int> = emptyMap()) {
    val price get() = dish.price + toppings.entries.sumOf { (topping, count) -> topping.price * count }

    fun with(topping: Topping, count: Int) =
        copy(toppings = if (count <= 0) toppings - topping else toppings + (topping to count.coerceAtMost(MAX_TOPPING)))
}

private data class Order(val number: Int, val lines: String, val total: Int)

private enum class PizzaTab(val label: String) { Menu("Menu"), Cart("Cart"), History("History") }

private fun money(cents: Int) = "$${cents / 100}.${(cents % 100).toString().padStart(2, '0')}"

@Composable
internal fun LazyPizzaDemo(toaster: Toaster) {
    var tab by remember { mutableStateOf(PizzaTab.Menu) }
    var category by remember { mutableStateOf(Category.Pizza) }
    var query by remember { mutableStateOf("") }
    var choosing by remember { mutableStateOf<Choice?>(null) }
    var cart by remember { mutableStateOf(emptyMap<Choice, Int>()) }
    var orders by remember { mutableStateOf(emptyList<Order>()) }

    Div({ classes("d-app") }) {
        val choice = choosing
        when {
            tab == PizzaTab.Menu && choice != null -> DishDetail(
                choice,
                onChange = { choosing = it },
                onBack = { choosing = null },
                onAdd = {
                    cart = cart + (choice to (cart[choice] ?: 0) + 1)
                    choosing = null
                    toaster.show("${choice.dish.label} added to cart")
                },
            )
            tab == PizzaTab.Menu -> Menu(
                query, { query = it },
                category, { category = it; query = "" },
                onPick = { choosing = Choice(it) },
            )
            tab == PizzaTab.Cart -> Cart(
                cart,
                onCount = { line, count -> cart = if (count <= 0) cart - line else cart + (line to count) },
                onCheckout = {
                    val lines = cart.entries.joinToString { (line, count) -> "$count x ${line.dish.label}" }
                    orders = listOf(Order(FIRST_ORDER + orders.size, lines, cart.total())) + orders
                    cart = emptyMap()
                    tab = PizzaTab.History
                    toaster.show("Order placed for the earliest time")
                },
            )
            else -> Orders(orders)
        }
        Div({ classes("z-tabs") }) {
            PizzaTab.entries.forEach {
                Btn(pressed = it == tab, onClick = { tab = it; choosing = null }) {
                    I()
                    Text(it.label)
                    val count = cart.values.sum()
                    if (it == PizzaTab.Cart && count > 0) Span({ classes("z-badge") }) { Text("$count") }
                }
            }
        }
    }
}

private fun Map<Choice, Int>.total() = entries.sumOf { (line, count) -> line.price * count }

@Composable
private fun DishPicture(dish: Dish) = Span({ classes("z-pic") }) {
    if (dish.photo != null) Img(image(dish.photo), "") else I({ attr("style", "background:${dish.swatch}") })
}

@Composable
private fun Menu(
    query: String, onQuery: (String) -> Unit,
    category: Category, onCategory: (Category) -> Unit,
    onPick: (Dish) -> Unit,
) = Div({ classes("d-scroll") }) {
    val search = query.trim()
    val dishes = Dish.entries.filter {
        if (search.isEmpty()) it.category == category
        else it.label.contains(search, ignoreCase = true) || it.description.contains(search, ignoreCase = true)
    }

    B({ classes("z-brand") }) { Text("LazyPizza") }
    DemoField(query, "Search for delicious food...", "Search the menu", onChange = onQuery)
    Div({ classes("z-cats") }) {
        Category.entries.forEach {
            Btn(pressed = search.isEmpty() && it == category, onClick = { onCategory(it) }) { Text(it.label) }
        }
    }
    Small({ classes("z-label") }) { Text(if (search.isEmpty()) category.title else "Results") }
    dishes.forEach { dish ->
        Btn("z-dish", onClick = { onPick(dish) }) {
            DishPicture(dish)
            Span {
                B { Text(dish.label) }
                Small { Text(dish.description) }
                Span({ classes("z-price") }) { Text(money(dish.price)) }
            }
        }
    }
    if (dishes.isEmpty()) P({ classes("d-empty") }) { Text("Nothing matches that search.") }
}

@Composable
private fun DishDetail(choice: Choice, onChange: (Choice) -> Unit, onBack: () -> Unit, onAdd: () -> Unit) {
    Div({ classes("z-detail") }) {
        BackButton(onBack)
        DishPicture(choice.dish)
        Div({ classes("z-sheet") }) {
            B { Text(choice.dish.label) }
            Small { Text(choice.dish.description) }
            if (choice.dish.category == Category.Pizza) {
                Small({ classes("z-label") }) { Text("Add extra toppings") }
                Div({ classes("z-toppings") }) {
                    Topping.entries.forEach { topping ->
                        val count = choice.toppings[topping] ?: 0
                        Div({ if (count > 0) classes("on") }) {
                            I({ attr("style", "background:${topping.color}") })
                            Small { Text(topping.label) }
                            if (count == 0) {
                                Btn(label = "Add ${topping.label}, ${money(topping.price)}", onClick = { onChange(choice.with(topping, 1)) }) {
                                    Text(money(topping.price))
                                }
                            } else {
                                Stepper(topping.label, count) { onChange(choice.with(topping, it)) }
                            }
                        }
                    }
                }
            }
        }
    }
    Btn("z-cta", onClick = onAdd) { Text("Add to Cart for ${money(choice.price)}") }
}

@Composable
private fun Stepper(what: String, count: Int, onCount: (Int) -> Unit) = Span({ classes("z-step") }) {
    Btn(label = "Less $what", onClick = { onCount(count - 1) }) { Text("−") }
    Text("$count")
    Btn(label = "More $what", onClick = { onCount(count + 1) }) { Text("+") }
}

@Composable
private fun Cart(cart: Map<Choice, Int>, onCount: (Choice, Int) -> Unit, onCheckout: () -> Unit) {
    Div({ classes("d-scroll") }) {
        B({ classes("z-title") }) { Text("Cart") }
        if (cart.isEmpty()) P({ classes("d-empty") }) { Text("Your cart is empty. Pick something from the menu.") }
        cart.forEach { (line, count) ->
            Div({ classes("z-line") }) {
                DishPicture(line.dish)
                Div {
                    B { Text(line.dish.label) }
                    Small {
                        Text(
                            when {
                                line.toppings.isNotEmpty() -> line.toppings.entries.joinToString { (topping, n) -> "${n}x ${topping.label}" }
                                line.dish.category == Category.Pizza -> "No extra toppings"
                                else -> line.dish.description
                            }
                        )
                    }
                    Stepper(line.dish.label, count) { onCount(line, it) }
                }
                B { Text(money(line.price * count)) }
            }
        }
    }
    if (cart.isNotEmpty()) Btn("z-cta", onClick = onCheckout) { Text("Proceed to Checkout (${money(cart.total())})") }
}

@Composable
private fun Orders(orders: List<Order>) = Div({ classes("d-scroll") }) {
    B({ classes("z-title") }) { Text("Order history") }
    if (orders.isEmpty()) P({ classes("d-empty") }) { Text("No orders yet.") }
    orders.forEach {
        Div({ classes("z-order") }) {
            Span {
                B { Text("Order #${it.number}") }
                Span { Text("Received") }
            }
            Small { Text(it.lines) }
            B { Text(money(it.total)) }
        }
    }
}
