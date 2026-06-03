package com.ffucks.kdtree

import scala.collection.mutable

/*case class Point(coordenates: Vector[Double]) {

    def dimension: Int = {
        coordenates.length
    }

    def distance(other: Point): Double = {
        math.sqrt(
            coordenates
                .zip(other.coordenates)
                .map { case (a, b) =>
                    math.pow(a - b, 2)
                }
                .sum
        )
    }

    def isInside(min: Point, max: Point): Boolean = {
        var i = 0

        while (i < coordenates.length) {
            val value = coordenates(i)
            if (value < min.coordenates(i) || value > max.coordenates(i)) {
                return false
            }
            i += 1
        }
        true
    }
}

case class KDNode(point: Point,
                 left: Option[KDNode],
                 right: Option[KDNode],
                 axis: Int)

class KDTree2(points: Seq[Point]) {

    val k: Int = {
        if (points.isEmpty) 0 else points.head.dimension
    }

    var root: Option[KDNode] = {
        build(points.toVector, depth = 0)
    }

    private def build(points: Vector[Point], depth: Int): Option[KDNode] = {
        if (points.isEmpty) {
            return None
        }

        val axis = depth % k

        val sorted = {
            points.sortBy(p => p.coordenates(axis))
        }

        val medianIdx = {
            sorted.length / 2
        }

        Some(
            KDNode(
                point = sorted(medianIdx),
                left = build(sorted.take(medianIdx), depth + 1),
                right = build(sorted.drop(medianIdx + 1), depth + 1),
                axis = axis
            )
        )
    }

    def contains(target: Point): Boolean = {

        def search(node: Option[KDNode], depth: Int): Boolean = {
            node match {
                case None => false

                case Some(n) => {
                    if (n.point == target) {
                        return true
                    }

                    val axis = depth % k

                    if (target.coordenates(axis) < n.point.coordenates(axis)) {
                        search(n.left, depth + 1)
                    } else {
                        search(n.right, depth + 1)
                    }
                }
            }
        }

        search(root, 0)
    }

    def nearestNeighbor(target: Point): Option[Point] = {

        def search(node: Option[KDNode],
                   best: Option[Point],
                   bestDist: Double): (Option[Point], Double) = {

            if (node.isEmpty) {
                return (best, bestDist)
            }

            val n = node.get

            val currentDist = target.distance(n.point)

            var currentBest = best
            var currentBestDist = bestDist

            if (currentDist < currentBestDist) {
                currentBest = Some(n.point)
                currentBestDist = currentDist
            }

            val axis = n.axis
            val goLeft = target.coordenates(axis) < n.point.coordenates(axis)

            val firstBranch = if (goLeft) n.left else n.right

            val secondBranch = if (goLeft) n.right else n.left

            val (bestAfterFirst, distAfterFirst) =
                search(firstBranch, currentBest, currentBestDist)

            currentBest = bestAfterFirst
            currentBestDist = distAfterFirst

            val axisDistance = math.abs(target.coordenates(axis) - n.point.coordenates(axis))

            if (axisDistance < currentBestDist) {
                val (bestAfterSecond, distAfterSecond) =
                    search(secondBranch, currentBest, currentBestDist)

                currentBest = bestAfterSecond
                currentBestDist = distAfterSecond
            }

            (currentBest, currentBestDist)
        }

        val (bestPoint, _) = search(root, None, Double.MaxValue)

        bestPoint
    }

    def rangeSearch(min: Point, max: Point): Seq[Point] = {

        val result = mutable.ArrayBuffer[Point]()

        def search(node: Option[KDNode]): Unit = {

            if (node.isEmpty) {
                return
            }

            val n = node.get

            if (n.point.isInside(min, max)) {
                result += n.point
            }

            val axis = n.axis

            val nodeValue = n.point.coordenates(axis)
            val minValue = min.coordenates(axis)
            val maxValue = max.coordenates(axis)

            if (minValue <= nodeValue) {
                search(n.left)
            }

            if (maxValue >= nodeValue) {
                search(n.right)
            }
        }

        search(root)

        result.toSeq
    }

    def kNearestNeighbors(target: Point, kNeighbors: Int): Seq[Point] = {

        implicit val ordering: Ordering[(Double, Point)] = {
            Ordering.by[(Double, Point), Double](_._1)
        }

        val heap = mutable.PriorityQueue[(Double, Point)]()

        def search(node: Option[KDNode]): Unit = {

            if (node.isEmpty) {
                return
            }

            val n = node.get

            val distance = target.distance(n.point)

            heap.enqueue((distance, n.point))

            if (heap.size > kNeighbors) {
                heap.dequeue()
            }

            val axis = n.axis

            val goLeft = {
                target.coordenates(axis) < n.point.coordenates(axis)
            }

            val firstBranch = {
                if (goLeft) n.left else n.right
            }

            val secondBranch = {
                if (goLeft) n.right else n.left
            }

            search(firstBranch)

            val worstBestDistance = {
                if (heap.isEmpty) Double.MaxValue
                else heap.head._1
            }

            val axisDistance = {
                math.abs(
                    target.coordenates(axis) - n.point.coordenates(axis)
                )
            }

            if (heap.size < kNeighbors || axisDistance < worstBestDistance) {
                search(secondBranch)
            }
        }

        search(root)
        heap.toSeq.sortBy(_._1).map(_._2)
    }

    def insert(point: Point): Unit = {

        def insertNode(node: Option[KDNode], depth: Int): Option[KDNode] = {
            node match {
                case None =>
                    Some(KDNode(
                            point = point,
                            left = None,
                            right = None,
                            axis = depth % k))

                case Some(n) =>
                    val axis = depth % k
                    if (point.coordenates(axis) < n.point.coordenates(axis)) {
                        Some(
                            KDNode(point = n.point,
                                left = insertNode(n.left, depth + 1),
                                right = n.right,
                                axis = n.axis)
                        )

                    } else {
                        Some(KDNode(
                                point = n.point,
                                left = n.left,
                                right = insertNode(n.right, depth + 1),
                                axis = n.axis))
                    }
            }
        }
        root = insertNode(root, 0)
    }
}*/