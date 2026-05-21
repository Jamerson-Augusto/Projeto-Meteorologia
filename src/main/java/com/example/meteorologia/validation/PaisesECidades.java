package com.example.meteorologia.validation;

import java.util.List;
import java.util.Map;

public class PaisesECidades {

    public static final Map<String, List<String>> PAISES_E_CIDADES = Map.ofEntries(

        Map.entry("brasil", List.of(
            "sao paulo", "rio de janeiro", "brasilia", "salvador", "fortaleza",
            "belo horizonte", "manaus", "curitiba", "recife", "porto alegre",
            "belem", "goiania", "florianopolis", "maceio", "natal",
            "teresina", "campo grande", "joao pessoa", "aracaju", "porto velho",
            "macapa", "cuiaba", "rio branco", "boa vista", "palmas",
            "sao luis", "vitoria", "macae", "santos", "campinas"
        )),

        Map.entry("estados unidos", List.of(
            "new york", "los angeles", "chicago", "houston", "phoenix",
            "philadelphia", "san antonio", "san diego", "dallas", "san jose",
            "austin", "jacksonville", "fort worth", "columbus", "charlotte",
            "indianapolis", "san francisco", "seattle", "denver", "nashville",
            "miami", "boston", "las vegas", "portland", "memphis",
            "washington", "atlanta", "los angeles", "honolulu", "anchorage"
        )),

        Map.entry("canada", List.of(
            "toronto", "montreal", "vancouver", "calgary", "edmonton",
            "ottawa", "winnipeg", "quebec", "hamilton", "kitchener",
            "london", "victoria", "halifax", "oshawa", "windsor",
            "saskatoon", "regina", "sherbrooke", "barrie", "kelowna"
        )),

        Map.entry("argentina", List.of(
            "buenos aires", "cordoba", "rosario", "mendoza", "tucuman",
            "la plata", "mar del plata", "salta", "santa fe", "san juan",
            "resistencia", "santiago del estero", "corrientes", "posadas", "bahia blanca",
            "neuquen", "parana", "formosa", "san salvador de jujuy", "rio cuarto"
        )),

        Map.entry("portugal", List.of(
            "lisboa", "porto", "braga", "setubal", "coimbra",
            "funchal", "almada", "agueda", "loures", "amadora",
            "evora", "faro", "aveiro", "leiria", "viseu",
            "guimaraes", "cascais", "sintra", "vila nova de gaia", "matosinhos"
        )),

        Map.entry("espanha", List.of(
            "madrid", "barcelona", "valencia", "sevilla", "zaragoza",
            "malaga", "murcia", "palma", "las palmas", "bilbao",
            "alicante", "cordoba", "valladolid", "vigo", "gijon",
            "hospitalet", "vitoria", "la coruna", "granada", "elche"
        )),

        Map.entry("franca", List.of(
            "paris", "marseille", "lyon", "toulouse", "nice",
            "nantes", "strasbourg", "montpellier", "bordeaux", "lille",
            "rennes", "reims", "le havre", "saint-etienne", "toulon",
            "grenoble", "dijon", "nimes", "aix-en-provence", "brest"
        )),

        Map.entry("alemanha", List.of(
            "berlim", "hamburgo", "munique", "colonia", "frankfurt",
            "estugarda", "dusseldorf", "dortmund", "essen", "leipzig",
            "bremen", "dresden", "hannover", "nuremberga", "duisburg",
            "bochum", "wuppertal", "bielefeld", "bonn", "munster"
        )),

        Map.entry("italia", List.of(
            "roma", "milao", "napoles", "turim", "palermo",
            "genova", "bolonha", "florenca", "bari", "catania",
            "veneza", "verona", "messina", "padua", "trieste",
            "taranto", "brescia", "prato", "reggio calabria", "modena"
        )),

        Map.entry("reino unido", List.of(
            "londres", "birmingham", "leeds", "glasgow", "sheffield",
            "bradford", "edinburgh", "liverpool", "manchester", "bristol",
            "wakefield", "cardiff", "coventry", "nottingham", "leicester",
            "sunderland", "belfast", "newcastle", "brighton", "oxford"
        )),

        Map.entry("china", List.of(
            "xangai", "pequim", "cantao", "chongqing", "tianjin",
            "wuhan", "chengdu", "nanjing", "xian", "hangzhou",
            "shenyang", "harbin", "qingdao", "dalian", "zhengzhou",
            "shenzhen", "jinan", "changchun", "kunming", "fuzhou"
        )),

        Map.entry("japao", List.of(
            "toquio", "yokohama", "osaka", "nagoya", "sapporo",
            "fukuoka", "kawasaki", "kobe", "kyoto", "saitama",
            "hiroshima", "sendai", "kitakyushu", "chiba", "sakai",
            "niigata", "hamamatsu", "kumamoto", "sagamihara", "okayama"
        )),

        Map.entry("australia", List.of(
            "sydney", "melbourne", "brisbane", "perth", "adelaide",
            "canberra", "hobart", "darwin", "gold coast", "newcastle",
            "wollongong", "geelong", "townsville", "cairns", "toowoomba",
            "ballarat", "bendigo", "launceston", "albury", "mackay"
        )),

        Map.entry("russia", List.of(
            "moscou", "sao petersburgo", "novosibirsk", "ecaterinburgo", "nizhniy novgorod",
            "cazã", "cheliabinsk", "omsk", "samara", "rostov do don",
            "ufa", "volgogrado", "perm", "krasnodar", "voronezh",
            "saratov", "krasnoiarsk", "toliatti", "izhevsk", "barnaul"
        )),

        Map.entry("mexico", List.of(
            "cidade do mexico", "guadalajara", "monterrey", "puebla", "tijuana",
            "leon", "juarez", "torreon", "san luis potosi", "merida",
            "mexicali", "aguascalientes", "cuernavaca", "acapulco", "cancun",
            "tampico", "chihuahua", "morelia", "hermosillo", "saltillo"
        )),

        Map.entry("india", List.of(
            "mumbai", "nova delhi", "bangalore", "hyderabad", "ahmedabad",
            "chennai", "kolkata", "surat", "pune", "jaipur",
            "lucknow", "kanpur", "nagpur", "indore", "thane",
            "bhopal", "visakhapatnam", "patna", "vadodara", "ghaziabad"
        )),

        Map.entry("colombia", List.of(
            "bogota", "medellin", "cali", "barranquilla", "cartagena",
            "cucuta", "bucaramanga", "pereira", "santa marta", "ibague",
            "manizales", "pasto", "armenia", "villavicencio", "monteria",
            "valledupar", "sincelejo", "popayan", "neiva", "riohacha"
        )),

        Map.entry("chile", List.of(
            "santiago", "valparaiso", "concepcion", "antofagasta", "vina del mar",
            "temuco", "rancagua", "talca", "arica", "iquique",
            "puerto montt", "coquimbo", "la serena", "osorno", "quilpue",
            "calama", "punta arenas", "los angeles", "quilicura", "san bernardo"
        )),

        Map.entry("africa do sul", List.of(
            "joanesburgo", "cidade do cabo", "durban", "pretoria", "soweto",
            "port elizabeth", "pietermaritzburg", "benoni", "tembisa", "east london",
            "vereeniging", "bloemfontein", "boksburg", "welkom", "kimberley",
            "polokwane", "nelspruit", "rustenburg", "george", "potchefstroom"
        )),

        Map.entry("egito", List.of(
            "cairo", "alexandria", "giza", "shubra el kheima", "port said",
            "suez", "luxor", "al mansura", "el mahalla el kubra", "tanta",
            "asyut", "ismailia", "faiyum", "zagazig", "aswan",
            "damietta", "damanhur", "minya", "beni suef", "hurghada"
        ))
    );

    public static boolean paisExiste(String pais) {
        return PAISES_E_CIDADES.containsKey(pais.toLowerCase());
    }

    public static boolean cidadeExisteNoPais(String cidade, String pais) {
        List<String> cidades = PAISES_E_CIDADES.get(pais.toLowerCase());
        if (cidades == null) return false;
        return cidades.contains(cidade.toLowerCase());
    }
}
