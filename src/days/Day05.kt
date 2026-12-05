package days

import Day

class Day05 : Day(5) {
    sealed interface Action {
        fun execute(input: Int, arg: String): Int
    }

    data object Append : Action {
        override fun execute(input: Int, arg: String): Int = "$input$arg".toInt()
    }

    data object Multiply : Action {
        override fun execute(input: Int, arg: String): Int = input * arg.toInt()
    }

    data object Divide : Action {
        override fun execute(input: Int, arg: String): Int = Math.floorDiv(input, arg.toInt())
    }

    data object Swap : Action {
        override fun execute(input: Int, arg: String): Int {
            val swap = arg.split("->")
            return input.toString().replace(swap[0], swap[1]).toInt()
        }
    }

    data object Oct : Action {
        override fun execute(input: Int, arg: String): Int = input.toString(8).toInt()
    }

    data object Bksp : Action {
        override fun execute(input: Int, arg: String): Int = input/10
    }

    val regex = Regex("""\[([^]]+)]""")
    val actions = regex.findAll(input.first()).map { getClassAndArg(it.groupValues[1]) }.toList()

    override fun part1(): Int {
        val nums = mutableSetOf(0)

        for ((action1, arg1) in actions) {
            if (!(action1 is Swap || action1 is Append)) continue
            if (action1 is Swap && arg1.first() != '0') continue

            val v1 = action1.execute(0, arg1)
            nums.add(v1)

            for ((action2, arg2) in actions) {
                val v2 = action2.execute(v1, arg2)

                nums.add(v2)

                for ((action3, arg3) in actions) {
                    val v3 = action3.execute(v2, arg3)

                    nums.add(v3)
                }
            }
        }

        return nums.sum()
    }

    override fun part2(): Int {
        val pending = arrayListOf<Int>()
        val nums = mutableSetOf(0)
        pending.addLast(0)

        while (pending.isNotEmpty()) {
            val current = pending.removeFirst()

            for ((action, arg) in actions) {
                if (current == 0 && action !is Swap && action !is Append) continue
                if (current == 0 && action is Swap && arg.first() != '0') continue

                val value = action.execute(current, arg)
                if (value.toString().length > 4) continue

                if (nums.add(value)) pending.addLast(value)
            }
        }

        return nums.sum()
    }

    fun getClassAndArg(i: String): Pair<Action, String> {
        return if (i.startsWith("*")) Multiply to i.removePrefix("*")
        else if (i.startsWith("/")) Divide to i.removePrefix("/")
        else if (i.contains("->")) Swap to i
        else if (i == "oct") Oct to i
        else if (i == "bksp") Bksp to i
        else Append to i
    }
}