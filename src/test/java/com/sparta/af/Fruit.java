package com.sparta.af;

import org.junit.jupiter.api.Test;

import java.util.List;

import static org.hamcrest.MatcherAssert.assertThat;
import static org.hamcrest.Matchers.*;

class Fruit {

    @Test
    void collectionMatchersExercise() {
        List<String> fruit = List.of(
                "apple", "pear", "banana", "peach", "pomegranate", "pineapple", "lemon"
        );

        assertThat(fruit, hasSize(7));
        assertThat(fruit, containsInRelativeOrder("apple", "banana", "pomegranate", "lemon"));
        assertThat(fruit, hasItems("banana", "pear"));
        assertThat(fruit, containsInAnyOrder("lemon", "pineapple", "pomegranate", "apple", "peach", "pear", "banana"));
        assertThat(fruit, not(hasItem("grap")));
        assertThat(fruit, not(hasItem(endsWith("z"))));
    }
}
