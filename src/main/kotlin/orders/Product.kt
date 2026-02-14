package orders

data class Product(
    val id: Int,
    val name: String,
    val price: Int
){
    override fun equals(other: Any?): Boolean {
        return if (other is Product) {
            other.id == this.id
        } else false
    }

    override fun hashCode(): Int {
        return id
    }
}
