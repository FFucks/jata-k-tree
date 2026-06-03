package com.ffucks.kdtree

import org.scalatest.funsuite.AnyFunSuite

/*class KDTreeTest extends AnyFunSuite {

    val points = Seq(
        Point(Vector(2, 3)),
        Point(Vector(5, 4)),
        Point(Vector(9, 6)),
        Point(Vector(4, 7)),
        Point(Vector(8, 1)),
        Point(Vector(7, 2))
    )

    val tree = new KDTree2(points)

    test("should contain existing points") {
        assert(tree.contains(Point(Vector(2, 3))))
        assert(tree.contains(Point(Vector(5, 4))))
        assert(tree.contains(Point(Vector(9, 6))))
    }

    test("should not contain non-existing point") {
        assert(!tree.contains(Point(Vector(10, 10))))
        assert(!tree.contains(Point(Vector(0, 0))))
    }

    test("should handle empty tree") {
        val emptyTree = new KDTree2(Seq.empty)
        assert(!emptyTree.contains(Point(Vector(1, 1))))
    }

    test("should work with single element") {
        val singleTree = new KDTree2(Seq(Point(Vector(1, 1))))
        assert(singleTree.contains(Point(Vector(1, 1))))
        assert(!singleTree.contains(Point(Vector(2, 2))))
    }

    test("should insert new point") {
        val newPoint = Point(Vector(10, 10))
        tree.insert(newPoint)
        assert(tree.contains(newPoint))
    }

    test("should insert multiple points") {
        tree.insert(Point(Vector(20, 20)))
        tree.insert(Point(Vector(30, 30)))
        tree.insert(Point(Vector(40, 40)))
        assert(tree.contains(Point(Vector(20, 20))))
        assert(tree.contains(Point(Vector(30, 30))))
        assert(tree.contains(Point(Vector(40, 40))))
    }

    test("should find points inside range") {

        val results = tree.rangeSearch(
            min = Point(Vector(3, 2)),
            max = Point(Vector(8, 5))
        )

        assert(results.contains(Point(Vector(5, 4))))
        assert(results.contains(Point(Vector(7, 2))))

        assert(!results.contains(Point(Vector(2, 3))))
        assert(!results.contains(Point(Vector(9, 6))))
    }

    test("should find k nearest neighbors") {

        val results = tree.kNearestNeighbors(
            target = Point(Vector(9, 2)),
            kNeighbors = 3
        )

        assert(results.length == 3)

        println(results)
    }

    val target = Point(Vector(9, 2))
    val nearest = tree.nearestNeighbor(target)
    println(s"Nearest neighbor value: ${nearest}, for target: ${target}")
}*/