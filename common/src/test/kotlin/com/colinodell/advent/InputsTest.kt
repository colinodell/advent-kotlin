package com.colinodell.advent

import com.colinodell.advent.Inputs.inputAsListOfInt
import com.colinodell.advent.Inputs.inputAsListOfLong
import com.colinodell.advent.Inputs.inputAsListOfString
import com.colinodell.advent.Inputs.inputAsString
import com.colinodell.advent.Inputs.inputAsText
import org.assertj.core.api.Assertions.assertThat
import org.assertj.core.api.Assertions.assertThatThrownBy
import org.junit.jupiter.api.Nested
import org.junit.jupiter.api.Test

class InputsTest {
    @Nested
    inner class InputAsTextTests {
        @Test
        fun `reads file as-is into a String`() {
            assertThat(inputAsText("read_file_test.txt"))
                .isEqualTo("1\n2\n3")
        }

        @Test
        fun `throws exception when file does not exist`() {
            assertThatThrownBy {
                inputAsText("this_does_not_exist.txt")
            }.isInstanceOf(IllegalArgumentException::class.java)
        }
    }

    @Nested
    inner class InputAsListTests {
        @Test
        fun `reads lines as Strings`() {
            assertThat(inputAsListOfString("read_file_test.txt"))
                .hasSize(3)
                .containsExactly("1", "2", "3")
        }

        @Test
        fun `throws exception when file does not exist`() {
            assertThatThrownBy {
                inputAsListOfString("this_does_not_exist.txt")
            }.isInstanceOf(IllegalArgumentException::class.java)
        }
    }

    @Nested
    inner class InputAsStringTests {
        @Test
        fun `concatenates lines without delimiter`() {
            assertThat(inputAsString("read_file_test.txt"))
                .isEqualTo("123")
        }

        @Test
        fun `concatenates lines with delimiter`() {
            assertThat(inputAsString(fileName = "read_file_test.txt", delimiter = ":::"))
                .isEqualTo("1:::2:::3")
        }

        @Test
        fun `throws exception when file does not exist`() {
            assertThatThrownBy {
                inputAsString("this_does_not_exist.txt", delimiter = "???")
            }.isInstanceOf(IllegalArgumentException::class.java)
        }
    }

    @Nested
    inner class InputAsNumbersTests {
        @Test
        fun `reads lines as Ints`() {
            assertThat(inputAsListOfInt("read_file_test.txt"))
                .containsExactly(1, 2, 3)
        }

        @Test
        fun `reads lines as Longs`() {
            assertThat(inputAsListOfLong("read_file_test.txt"))
                .containsExactly(1L, 2L, 3L)
        }
    }
}
