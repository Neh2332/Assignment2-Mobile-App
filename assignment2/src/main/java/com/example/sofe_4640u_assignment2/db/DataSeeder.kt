package com.example.sofe_4640u_assignment2.db

import android.content.Context
import com.example.sofe_4640u_assignment2.model.Location

/**
 * This class is responsible for seeding the database with initial data.
 * It adds a list of predefined locations to the database if the database is empty.
 */
class DataSeeder(context: Context) {

    private val dataSource: LocationDataSource = LocationDataSource(context)

    /**
     * Seeds the database with a list of predefined locations.
     * This method checks if the database is empty before adding the locations.
     */
    fun seedData() {
        if (dataSource.getAllLocations().isNotEmpty()) {
            return
        }

        val locations = listOf(
            Location(0, "CN Tower", 43.6426, -79.3871),
            Location(0, "Royal Ontario Museum", 43.6677, -79.3948),
            Location(0, "Casa Loma", 43.6780, -79.4095),
            Location(0, "Ripley's Aquarium of Canada", 43.6424, -79.3860),
            Location(0, "High Park", 43.6465, -79.4637),
            Location(0, "Toronto Zoo", 43.8202, -79.1829),
            Location(0, "Art Gallery of Ontario", 43.6536, -79.3925),
            Location(0, "St. Lawrence Market", 43.6488, -79.3717),
            Location(0, "Distillery District", 43.6503, -79.3599),
            Location(0, "Nathan Phillips Square", 43.6534, -79.3839),
            Location(0, "Toronto Islands", 43.6204, -79.3787),
            Location(0, "Scotiabank Arena", 43.6435, -79.3791),
            Location(0, "Rogers Centre", 43.6414, -79.3894),
            Location(0, "Eaton Centre", 43.6561, -79.3802),
            Location(0, "Hockey Hall of Fame", 43.6472, -79.3777),
            Location(0, "Ontario Science Centre", 43.7169, -79.3389),
            Location(0, "Canada's Wonderland", 43.8429, -79.5393),
            Location(0, "Vaughan Mills", 43.8266, -79.5379),
            Location(0, "Square One Shopping Centre", 43.5945, -79.6445),
            Location(0, "Mississauga Celebration Square", 43.5894, -79.6445),
            Location(0, "Bramalea City Centre", 43.7174, -79.7569),
            Location(0, "Gage Park", 43.6885, -79.7633),
            Location(0, "Markham Museum", 43.8796, -79.2604),
            Location(0, "Pacific Mall", 43.8491, -79.3266),
            Location(0, "Unionville Main Street", 43.8664, -79.3113),
            Location(0, "Richmond Hill Centre for the Performing Arts", 43.8794, -79.4359),
            Location(0, "Hillcrest Mall", 43.8693, -79.4453),
            Location(0, "Pickering Town Centre", 43.8353, -79.0871),
            Location(0, "Ajax Waterfront Park", 43.8253, -79.0382),
            Location(0, "Oshawa Centre", 43.8943, -78.8942),
            Location(0, "Parkwood Estate", 43.9008, -78.8658),
            Location(0, "Toronto Pearson International Airport", 43.6777, -79.6248),
            Location(0, "Billy Bishop Toronto City Airport", 43.6275, -79.3962),
            Location(0, "University of Toronto - St. George Campus", 43.6629, -79.3957),
            Location(0, "York University", 43.7735, -79.5019),
            Location(0, "Ryerson University", 43.6577, -79.3788),
            Location(0, "OCAD University", 43.6529, -79.3912),
            Location(0, "George Brown College - Casa Loma Campus", 43.6761, -79.4101),
            Location(0, "Seneca College - Newnham Campus", 43.7959, -79.3457),
            Location(0, "Humber College - North Campus", 43.7315, -79.6019),
            Location(0, "Centennial College - Progress Campus", 43.7842, -79.2284),
            Location(0, "Sheridan College - Hazel McCallion Campus", 43.5908, -79.6456),
            Location(0, "Downsview Park", 43.7404, -79.4903),
            Location(0, "Sunnybrook Park", 43.7195, -79.3642),
            Location(0, "Edwards Gardens", 43.7377, -79.3599),
            Location(0, "Toronto Botanical Garden", 43.7377, -79.3599),
            Location(0, "Riverdale Farm", 43.6665, -79.3664),
            Location(0, "Woodbine Beach", 43.6626, -79.3033),
            Location(0, "Scarborough Bluffs", 43.7045, -79.2362),
            Location(0, "Rouge National Urban Park", 43.8166, -79.1668),
            Location(0, "Kensington Market", 43.6544, -79.4001),
            Location(0, "Chinatown, Toronto", 43.6528, -79.3975),
            Location(0, "Greektown on the Danforth", 43.6771, -79.3522),
            Location(0, "Little Italy, Toronto", 43.6550, -79.4153),
            Location(0, "Koreatown, Toronto", 43.6621, -79.4221),
            Location(0, "Yonge-Dundas Square", 43.6561, -79.3802),
            Location(0, "Harbourfront Centre", 43.6387, -79.3822),
            Location(0, "BMO Field", 43.6328, -79.4185),
            Location(0, "Exhibition Place", 43.6328, -79.4185),
            Location(0, "Ontario Place", 43.6283, -79.4139),
            Location(0, "Black Creek Pioneer Village", 43.7721, -79.5167),
            Location(0, "Aga Khan Museum", 43.7255, -79.3322),
            Location(0, "Bata Shoe Museum", 43.6669, -79.4001),
            Location(0, "Gardiner Museum", 43.6683, -79.3932),
            Location(0, "Textile Museum of Canada", 43.6548, -79.3861),
            Location(0, "Museum of Contemporary Art Toronto", 43.6621, -79.4221),
            Location(0, "Woodbine Racetrack", 43.7135, -79.6039),
            Location(0, "Toronto Congress Centre", 43.6903, -79.5903),
            Location(0, "International Centre", 43.6903, -79.6103),
            Location(0, "Paramount Fine Foods Centre", 43.6203, -79.6803),
            Location(0, "FirstOntario Centre", 43.2577, -79.8701),
            Location(0, "Tim Hortons Field", 43.2520, -79.8320),
            Location(0, "Royal Botanical Gardens", 43.2927, -79.8653),
            Location(0, "Dundurn Castle", 43.2696, -79.8842),
            Location(0, "Art Gallery of Hamilton", 43.2577, -79.8701),
            Location(0, "Canadian Warplane Heritage Museum", 43.1596, -79.9341),
            Location(0, "McMaster University", 43.2609, -79.9192),
            Location(0, "Mohawk College", 43.2397, -79.8874),
            Location(0, "Burlington Waterfront Trail", 43.3226, -79.7990),
            Location(0, "Spencer Smith Park", 43.3226, -79.7990),
            Location(0, "Mount Nemo Conservation Area", 43.4333, -79.8833),
            Location(0, "Rattlesnake Point Conservation Area", 43.4667, -79.9167),
            Location(0, "Kelso Conservation Area", 43.5000, -79.9500),
            Location(0, "Milton GO Station", 43.5167, -79.8833),
            Location(0, "Oakville GO Station", 43.4500, -79.7000),
            Location(0, "Bronte Creek Provincial Park", 43.4167, -79.7667),
            Location(0, "Coronation Park", 43.4167, -79.7167),
            Location(0, "Gairloch Gardens", 43.4333, -79.6833),
            Location(0, "Oakville Lighthouse", 43.4333, -79.6667),
            Location(0, "Streetsville GO Station", 43.5833, -79.7167),
            Location(0, "Port Credit GO Station", 43.5500, -79.6000),
            Location(0, "Heart Lake Conservation Area", 43.7333, -79.8000),
            Location(0, "Professor's Lake", 43.7500, -79.7667),
            Location(0, "Chinguacousy Park", 43.7000, -79.7833),
            Location(0, "Wild Water Kingdom", 43.7333, -79.6333)
        )

        for (location in locations) {
            dataSource.addLocation(location)
        }
    }
}