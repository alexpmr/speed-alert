import XCTest
@testable import PT2VHFSpeedAlert

/// Same cases as Android RoadTextTest.kt: a found road shows no data source (OSM, region); statuses stay.
final class RoadTextTests: XCTestCase {
    func testFoundRoadShowsNoDataSource() {
        let r = RoadMatch.found(speed: 60, name: "Eixo Monumental")
        XCTAssertEqual(r.source, "")
        XCTAssertEqual(r.speed, 60)
        XCTAssertEqual(r.name, "Eixo Monumental")
    }
    func testFoundRoadWithoutNameKeepsPlaceholder() {
        XCTAssertEqual(RoadMatch.found(speed: nil, name: "").name, "Via não identificada")
    }
    func testManualLimitLabel() {
        XCTAssertEqual(RoadMatch.withManual(false, ""), "")
        XCTAssertEqual(RoadMatch.withManual(false, "VIA AMBÍGUA"), "VIA AMBÍGUA")
        XCTAssertEqual(RoadMatch.withManual(true, ""), "MANUAL")
        XCTAssertEqual(RoadMatch.withManual(true, "VIA AMBÍGUA"), "MANUAL • VIA AMBÍGUA")
    }
}
