package com.example.pokedex.database.Utilidades;

import java.util.ArrayList;
import java.util.Arrays;

/**
 * Clase que contiene la información necesaria para inicializar la DB.
 */
public class Utilidades_Database {
    // saber el id del pokemon actual.
    static int idPokemon = 1;

    // Saber si tenemos la sesión iniciada.
    static boolean login = false;

    // Asociamos el nombre del usuario conectado.
    static String user = "";

    public static boolean isLogin() {
        return login;
    }

    public static void setLogin(boolean login) {
        Utilidades_Database.login = login;
    }

    public static String getUser() {
        return user;
    }

    public static void setUser(String user) {
        Utilidades_Database.user = user;
    }

    public static int getIdPokemon() {
        return idPokemon;
    }

    public static void setIdPokemon(int idPokemon) {
        Utilidades_Database.idPokemon = idPokemon;
    }

    // --- Pokemon --- //
    static ArrayList<String> pokemons = new ArrayList<>(Arrays.asList(
            "Bulbasaur:Un Pokémon de tipo Planta/Veneno con un bulbo en su espalda que crece.",
            "Ivysaur:La etapa evolutiva de Bulbasaur, con una flor más grande en su espalda.",
            "Venusaur:La evolución final de Bulbasaur, con un bulbo grande y una gran flor en su espalda.",
            "Charmander:Un pequeño lagarto de fuego con una llama en su cola.",
            "Charmeleon:La evolución de Charmander, un dragón de fuego con una cola más larga y llameante.",
            "Charizard:La forma final de Charmander, un dragón con alas que puede volar y lanzar fuego.",
            "Squirtle:Una tortuga de agua con una concha que lanza agua por su boca.",
            "Wartortle:La evolución de Squirtle, con colmillos y una cola más larga.",
            "Blastoise:La forma final de Squirtle, con cañones de agua en su espalda.",
            "Caterpie:Una oruga verde con antenas y una habilidad para lanzar hilos de seda.",
            "Metapod:La evolución de Caterpie, un capullo que se endurece para protegerse.",
            "Butterfree:La etapa final de Caterpie, una mariposa con habilidades psíquicas y alas coloridas.",
            "Weedle:Una oruga con cuernos venenosos en su cabeza.",
            "Kakuna:La evolución de Weedle, similar a Metapod pero con cuernos venenosos.",
            "Beedrill:La etapa final de Weedle, una avispa con aguijones venenosos.",
            "Pidgey:Un pequeño pájaro común que vuela por los cielos.",
            "Pidgeotto:La evolución de Pidgey, un ave más grande con garras afiladas.",
            "Pidgeot:La forma final de Pidgey, un majestuoso pájaro con gran envergadura.",
            "Rattata:Una pequeña rata normalmente encontrada en ciudades.",
            "Raticate:La evolución de Rattata, una rata más grande y feroz.",
            "Spearow:Un pájaro pequeño y agresivo que caza insectos.",
            "Fearow:La evolución de Spearow, un pájaro grande y rápido.",
            "Ekans:Una serpiente venenosa con una marca en su espalda.",
            "Arbok:La evolución de Ekans, una serpiente más grande con una cara aterradora.",
            "Pikachu:Un Pokémon eléctrico reconocido por su cola en forma de rayo.",
            "Raichu:La evolución de Pikachu, un Pokémon más grande y poderoso con electricidad.",
            "Sandshrew:Un Pokémon de tipo Tierra con púas en su espalda.",
            "Sandslash:La evolución de Sandshrew, con garras afiladas y púas más largas.",
            "Nidoran♀:Un Pokémon venenoso de género femenino.",
            "Nidorina:La evolución de Nidoran♀, más grande y con cuernos.",
            "Nidoqueen:La forma final de Nidoran♀, un Pokémon grande y poderoso.",
            "Nidoran♂:Un Pokémon venenoso de género masculino.",
            "Nidorino:La evolución de Nidoran♂, más grande y con cuernos más largos.",
            "Nidoking:La forma final de Nidoran♂, un Pokémon grande y poderoso.",
            "Clefairy:Un Pokémon de tipo Hada con forma similar a un hada.",
            "Clefable:La evolución de Clefairy, más grande y con alas en la espalda.",
            "Vulpix:Un zorro pequeño de tipo Fuego con seis colas.",
            "Ninetales:La evolución de Vulpix, un zorro majestuoso con nueve colas.",
            "Jigglypuff:Un Pokémon redondo de tipo Hada que canta canciones adormecedoras.",
            "Wigglytuff:La evolución de Jigglypuff, más grande y con habilidades vocales.",
            "Zubat:Un murciélago de tipo Veneno/Volador común en cuevas.",
            "Golbat:La evolución de Zubat, más grande y con colmillos afilados.",
            "Oddish:Una pequeña planta con pies y hojas.",
            "Gloom:La evolución de Oddish, con una flor en su cabeza y emanando mal olor.",
            "Vileplume:La forma final de Oddish, una planta más grande y con una flor vistosa.",
            "Paras:Un pequeño hongo con habilidades de parásito.",
            "Parasect:La evolución de Paras, un hongo más grande y con garras.",
            "Venonat:Un Pokémon insectoide de tipo Bicho/Veneno con grandes ojos rojos.",
            "Venomoth:La evolución de Venonat, un Pokémon más grande y poderoso.",
            "Diglett:Un pequeño Pokémon de tipo Tierra con una cabeza que sobresale del suelo.",
            "Dugtrio:La evolución de Diglett, tres cabezas emergiendo del suelo.",
            "Meowth:Un gato normalmente asociado con riqueza y dinero.",
            "Persian:La evolución de Meowth, un gato más grande y elegante.",
            "Psyduck:Un pato de tipo Agua con dolores de cabeza y poderes psíquicos.",
            "Golduck:La evolución de Psyduck, un pato más grande y poderoso.",
            "Mankey:Un Pokémon mono que se enfurece fácilmente.",
            "Primeape:La evolución de Mankey, un mono más grande y enojado.",
            "Growlithe:Un perro tipo Fuego leal y protector.",
            "Arcanine:La evolución de Growlithe, un majestuoso perro de fuego.",
            "Poliwag:Un pequeño renacuajo de tipo Agua.",
            "Poliwhirl:La evolución de Poliwag, un renacuajo más grande.",
            "Poliwrath:La forma final de Poliwag, un luchador de tipo Agua/Lucha.",
            "Abra:Un Pokémon psíquico con poderes telepáticos.",
            "Kadabra:La evolución de Abra, un Pokémon psíquico con cucharas dobladas",
            "Alakazam:La forma final de Abra, un poderoso Pokémon psíquico con gran habilidad mental.",
            "Machop:Un Pokémon luchador con una gran musculatura.",
            "Machoke:La evolución de Machop, un Pokémon luchador aún más fuerte.",
            "Machamp:La forma final de Machop, un Pokémon con cuatro brazos musculosos.",
            "Bellsprout:Una planta pequeña con forma de brote.",
            "Weepinbell:La evolución de Bellsprout, una planta más grande con hojas afiladas.",
            "Victreebel:La forma final de Bellsprout, una planta carnívora con una boca enorme.",
            "Tentacool:Un Pokémon acuático de tipo Agua/Veneno con tentáculos.",
            "Tentacruel:La evolución de Tentacool, un Pokémon más grande y peligroso con grandes tentáculos.",
            "Geodude:Un Pokémon de tipo Roca/Tierra con forma de roca.",
            "Graveler:La evolución de Geodude, una roca más grande y con múltiples brazos.",
            "Golem:La forma final de Geodude, una gran roca con brazos y piernas.",
            "Ponyta:Un caballo de fuego de tipo Fuego con crines llameantes.",
            "Rapidash:La evolución de Ponyta, un caballo más rápido y majestuoso.",
            "Slowpoke:Un Pokémon acuático/psíquico conocido por su lentitud.",
            "Slowbro:La evolución de Slowpoke, un Pokémon con una concha unida a su cola que aumenta su poder.",
            "Magnemite:Un Pokémon de tipo Eléctrico/Acero con imanes.",
            "Magneton:La evolución de Magnemite, compuesto por tres Magnemites unidos.",
            "Farfetch'd:Un Pokémon pájaro con un puerro que usa como arma.",
            "Doduo:Un Pokémon pájaro de dos cabezas que corre a gran velocidad.",
            "Dodrio:La evolución de Doduo, un Pokémon pájaro de tres cabezas que puede correr rápidamente.",
            "Seel:Una foca acuática con un pelaje suave.",
            "Dewgong:La evolución de Seel, una foca más grande y poderosa.",
            "Grimer:Un Pokémon de tipo Veneno de color púrpura con una apariencia pegajosa.",
            "Muk:La evolución de Grimer, un Pokémon de Veneno más grande y viscoso.",
            "Shellder:Un molusco de tipo Agua con una concha afilada.",
            "Cloyster:La evolución de Shellder, un Pokémon de tipo Agua/Hielo con una concha resistente.",
            "Gastly:Un Pokémon fantasmal de tipo Fantasma/Veneno.",
            "Haunter:La evolución de Gastly, un Pokémon más grande con habilidades para asustar.",
            "Gengar:La forma final de Gastly, un Pokémon poderoso y malicioso de tipo Fantasma/Veneno.",
            "Onix:Un Pokémon de tipo Roca/Tierra con un cuerpo de serpiente.",
            "Drowzee:Un Pokémon dormilón con habilidades psíquicas.",
            "Hypno:La evolución de Drowzee, un Pokémon psíquico que puede hipnotizar.",
            "Krabby:Un cangrejo de tipo Agua con una pinza grande.",
            "Kingler:La evolución de Krabby, un cangrejo más grande y con pinzas poderosas.",
            "Voltorb:Una bola con una cara que genera electricidad.",
            "Electrode:La evolución de Voltorb, una esfera más grande con mayor capacidad eléctrica.",
            "Exeggcute:Un conjunto de huevos de tipo Planta/Psíquico.",
            "Exeggutor:La evolución de Exeggcute, un conjunto de huevos que crecen en palmeras con cabezas.",
            "Cubone:Un Pokémon solitario con un cráneo como casco.",
            "Marowak:La evolución de Cubone, un Pokémon más grande con un hueso como arma.",
            "Hitmonlee:Un Pokémon luchador que usa movimientos de patadas.",
            "Hitmonchan:Un Pokémon luchador que usa movimientos de puños.",
            "Lickitung:Un Pokémon con una lengua extremadamente larga.",
            "Koffing:Un Pokémon de tipo Veneno con gas tóxico.",
            "Weezing:La evolución de Koffing, un Pokémon con dos cabezas y gases más tóxicos.",
            "Rhyhorn:Un Pokémon de tipo Tierra/Roca con piel dura.",
            "Rhydon:La evolución de Rhyhorn, un Pokémon más grande y poderoso con un cuerno afilado.",
            "Chansey:Un Pokémon de tipo Normal con gran capacidad de curación.",
            "Tangela:Un Pokémon de tipo Planta con enredaderas y hojas.",
            "Kangaskhan:Un Pokémon materno protector con una cría en su bolsa.",
            "Horsea:Un Pokémon de tipo Agua con forma de caballito de mar.",
            "Seadra:La evolución de Horsea, un Pokémon más grande con colas afiladas.",
            "Goldeen:Un pez dorado de tipo Agua.",
            "Seaking:La evolución de Goldeen, un pez más grande y poderoso.",
            "Staryu:Una estrella de mar de tipo Agua con gemas en su cuerpo.",
            "Starmie:La evolución de Staryu, una estrella de mar más grande con gemas que giran rápidamente.",
            "Mr. Mime:Un Pokémon de tipo Hada/Psíquico con habilidades de mimo.",
            "Scyther:Un Pokémon insecto/volador con cuchillas afiladas en sus brazos.",
            "Jynx:Un Pokémon de tipo Hielo/Psíquico con habilidades de canto hipnótico.",
            "Electabuzz:Un Pokémon eléctrico con habilidades de descarga eléctrica.",
            "Magmar:Un Pokémon de tipo Fuego con poderes ígneos.",
            "Pinsir:Un escarabajo de tipo Bicho con grandes pinzas.",
            "Tauros:Un Pokémon toro de tipo Normal conocido por su temperamento.",
            "Magikarp:Un pez de tipo Agua considerado muy débil.",
            "Gyarados:La forma final de Magikarp, un dragón de tipo Agua/Volador.",
            "Lapras:Un Pokémon acuático de tipo Agua/Hielo conocido por su amabilidad.",
            "Ditto:Un Pokémon transformista capaz de copiar las formas",
            "Eevee:Un Pokémon de tipo Normal con habilidades de evolución múltiple.",
            "Vaporeon:Una de las evoluciones de Eevee, un Pokémon de tipo Agua.",
            "Jolteon:Una de las evoluciones de Eevee, un Pokémon de tipo Eléctrico.",
            "Flareon:Una de las evoluciones de Eevee, un Pokémon de tipo Fuego.",
            "Porygon:Un Pokémon artificial creado a través de la programación informática.",
            "Omanyte:Un Pokémon antiguo de tipo Roca/Agua.",
            "Omastar:La evolución de Omanyte, un Pokémon con una concha espiral.",
            "Kabuto:Un Pokémon antiguo de tipo Roca/Agua.",
            "Kabutops:La evolución de Kabuto, un Pokémon con cuchillas afiladas.",
            "Aerodactyl:Un Pokémon de tipo Roca/Volador con habilidades de vuelo.",
            "Snorlax:Un Pokémon gigante de tipo Normal conocido por su apetito.",
            "Articuno:Uno de los legendarios pájaros de hielo.",
            "Zapdos:Uno de los legendarios pájaros eléctricos.",
            "Moltres:Uno de los legendarios pájaros de fuego.",
            "Dratini:Un pequeño dragón de tipo Dragón.",
            "Dragonair:La evolución de Dratini, un dragón más grande y elegante.",
            "Dragonite:La forma final de Dratini, un dragón masivo y poderoso.",
            "Mewtwo:Un Pokémon creado artificialmente con poderes psíquicos.",
            "Mew:Conocido como el Pokémon \"ancestral\", es un ser legendario con habilidades únicas."
    ));



    // --- Pokemon_Niveles --- //
    static String niveles_pokemon = "1, 1, 7, 13, 20, 27, 34, 41, 48\n" +
            "1, 1, 1, 13, 22, 30, 38, 46, 54\n" +
            "1, 1, 1, 1, 22, 30, 43, 55, 65\n" +
            "1, 1, 9, 15, 22, 30, 38, 46\n" +
            "1, 1, 1, 15, 24, 33, 42, 56\n" +
            "1, 1, 1, 1, 24, 36, 46, 55\n" +
            "1, 1, 8, 15, 22, 28, 35\n" +
            "1, 1, 1, 15, 24, 31, 39, 47\n" +
            "1, 1, 1, 1, 24, 31, 42, 52\n" +
            "1, 1\n" +
            "1,\n" +
            "1, 15, 16, 17, 21, 26, 28, 32\n" +
            "1, 1\n" +
            "1,\n" +
            "1, 16, 20, 25, 30, 35\n" +
            "1, 5, 12, 19, 28, 36, 44\n" +
            "1, 1, 12, 21, 31, 40, 49\n" +
            "1, 1, 1, 21, 31, 44, 54\n" +
            "1, 1, 7, 14, 23, 34\n" +
            "1, 1, 1, 14, 27, 41\n" +
            "1, 1, 9, 15, 22, 29, 36\n" +
            "1, 1, 1, 15, 25, 34, 43\n" +
            "1, 1, 10, 17, 24, 31, 38\n" +
            "1, 1, 1, 17, 27, 36, 47\n" +
            "1, 1, 6, 8, 11, 15, 20, 26, 33, 41\n" +
            "1, 1, 1\n" +
            "1, 10, 17, 24, 31, 38\n" +
            "1, 1, 17, 27, 36, 47\n" +
            "1, 1, 8, 14, 21, 29, 36, 43\n" +
            "1, 1, 14, 23, 32, 41, 50\n" +
            "1, 1, 1, 12\n" +
            "1, 1, 8, 14, 21, 29, 36, 43\n" +
            "1, 1, 1, 14, 23, 32, 41, 50\n" +
            "1, 1, 1, 1, 12\n" +
            "1, 1, 13, 18, 24, 31, 39, 48\n" +
            "1, 1, 1, 1\n" +
            "1, 1, 16, 21, 28, 35, 42\n" +
            "1, 1, 1, 1\n" +
            "1, 9, 14, 19, 24, 29, 34, 39\n" +
            "1, 1, 1, 1\n" +
            "1, 10, 15, 21, 28, 36\n" +
            "1, 1, 1, 10, 21, 32, 43\n" +
            "1, 15, 17, 19, 24, 33, 46\n" +
            "1, 1, 1, 19, 28, 38, 52\n" +
            "1, 1, 1, 1, 15\n" +
            "1, 13, 20, 27, 34, 41\n" +
            "1, 1, 1, 30, 39, 48\n" +
            "1, 1, 11, 19, 24, 27, 30, 35, 38, 43\n" +
            "1, 1, 1, 1, 1, 1, 30, 38, 43, 50\n" +
            "1, 15, 19, 24, 31, 40\n" +
            "1, 1, 1, 24, 35, 47\n" +
            "1, 1, 12, 17, 24, 33, 44\n" +
            "1, 1, 1, 1, 17, 37, 51\n" +
            "1, 28, 31, 36, 43, 52\n" +
            "1, 1, 1, 39, 48, 59\n" +
            "1, 1, 1, 1, 15, 21, 27, 33, 39\n" +
            "1, 1, 1, 1, 1, 1, 21, 27, 37, 46\n" +
            "1, 1, 18, 23, 30, 39, 50\n" +
            "1, 1, 1, 1\n" +
            "1, 16, 19, 25, 31, 38, 45\n" +
            "1, 1, 1, 26, 33, 41, 49\n" +
            "1, 1, 1, 1\n" +
            "1,\n" +
            "1,1, 16, 20, 27, 31, 38, 42\n" +
            "1, 1, 1, 1, 27, 31,3 8, 42\n" +
            "1, 20, 25, 32, 39, 46\n" +
            "1, 1, 1, 36, 44, 52\n" +
            "1, 1, 1, 36, 44, 52\n" +
            "1, 1, 13, 15, 18, 21, 26, 33, 42\n" +
            "1, 1, 1, 15, 18, 23, 29, 38, 49\n" +
            "1, 1, 1, 1, 13, 15\n" +
            "1, 7, 13, 18, 22, 27, 33, 40, 48\n" +
            "1, 1, 1, 18, 22, 27, 33, 40, 48\n" +
            "1, 11, 16, 21, 26, 31, 36\n" +
            "1, 1, 16, 21, 29, 36, 43\n" +
            "1, 1, 16, 21, 29, 36, 43\n" +
            "1, 30, 32, 35, 39, 43, 48\n" +
            "1, 1, 1, 1, 39, 47, 55\n" +
            "1, 18, 22, 27, 33, 40, 48\n" +
            "1, 1, 1, 27, 33, 37, 44, 55\n" +
            "1, 21, 25, 29, 35, 41, 47\n" +
            "1, 1, 1, 29, 38, 46, 54\n" +
            "1, 1, 7, 15, 23, 31, 39\n" +
            "1, 20, 24, 30, 36, 40, 44\n" +
            "1, 1, 1, 30, 39,45, 51\n" +
            "1, 30, 35, 40, 45, 50\n" +
            "1, 1, 1, 44, 50, 56\n" +
            "1, 1, 30 ,33, 37, 42, 48, 55\n" +
            "1, 1, 1, 33, 37, 45, 53, 60\n" +
            "1, 1, 18, 23, 30, 39, 50\n" +
            "1, 1, 1, 1, 50\n" +
            "1, 1, 1, 27, 35\n" +
            "1, 1, 1, 29, 38\n" +
            "1, 1, 1, 29,3 8\n" +
            "1, 1, 15, 19, 25, 33, 43\n" +
            "1, 1, 12, 17, 24, 29, 32, 37\n" +
            "1, 1, 1, 1, 24, 33, 37, 43\n" +
            "1, 1, 20, 25, 30, 35, 40\n" +
            "1, 1, 1, 25, 34, 42, 49\n" +
            "1, 1, 17, 22, 29, 36, 43\n" +
            "1, 1, 1, 22, 29, 40, 50\n" +
            "1, 1, 25, 28, 32, 37, 42, 48\n" +
            "1, 1, 28\n" +
            "1, 1, 1, 10, 25, 31, 38, 43, 46\n" +
            "1, 1, 1, 25, 33, 41, 48, 55\n" +
            "1, 1, 33, 38, 43, 48, 53\n" +
            "1, 1, 33, 38, 43, 48, 53\n" +
            "1, 1, 7, 15, 23, 31, 39\n" +
            "1, 1, 32, 37, 40, 45, 48\n" +
            "1, 1, 1, 39, 43, 49, 53\n" +
            "1, 30, 35, 40, 45, 50, 55\n" +
            "1, 1, 1, 1, 48, 55, 64\n" +
            "1, 1, 1, 24, 30, 38, 44, 48, 54\n" +
            "1, 1, 24, 29, 32, 36, 39, 45, 49\n" +
            "1, 1, 26, 31, 36, 41, 46\n" +
            "1, 19, 24, 30, 37, 45\n" +
            "1, 1, 24, 30, 41, 52\n" +
            "1, 1, 19, 24, 30, 37, 45, 54\n" +
            "1, 1, 1, 24, 30, 39, 48, 54\n" +
            "1, 17, 22, 27, 32, 37, 42, 47\n" +
            "1, 1, 1\n" +
            "1, 1, 23, 31, 39, 47\n" +
            "1, 17,20, 24, 29, 35, 42, 50\n" +
            "1, 1, 18, 23, 31, 39, 47, 58\n" +
            "1, 1, 34, 37, 42, 49, 54\n" +
            "1, 36, 39, 43, 48, 52, 55\n" +
            "1, 1, 25, 30, 36, 43, 49, 54\n" +
            "1, 21, 28, 35, 44, 51\n" +
            "1, 15\n" +
            "1, 20, 25, 32, 41, 52\n" +
            "1, 1, 16, 20, 25, 31, 38, 46\n" +
            "1,\n" +
            "1, 8, 16, 36, 27, 31, 37, 45\n" +
            "36, 1, 1, 1, 1, 8, 37, 40, 42, 44, 48, 54\n" +
            "1, 1, 1, 8, 37, 40, 42, 44, 48, 54\n" +
            "1, 1, 1, 8, 37, 40, 42, 44, 54\n" +
            "1, 1, 1, 23, 28, 35, 42\n" +
            "1, 1, 34, 39, 46, 53\n" +
            "1, 1, 1, 39, 44, 49\n" +
            "1, 1, 34, 39, 46, 53\n" +
            "1, 1, 1, 39, 44, 49\n" +
            "1, 1, 33, 38, 45, 54\n" +
            "1, 1, 1, 35, 41, 48, 56\n" +
            "1, 1, 51, 55, 60\n" +
            "1, 1, 51, 55, 60\n" +
            "1, 1, 51, 55, 60\n" +
            "1, 1, 10, 20, 30, 40, 50\n" +
            "1, 1, 1, 20, 35, 45, 55\n" +
            "1, 1, 1, 1, 35, 45, 60\n" +
            "1, 1, 1, 1, 63, 70, 75, 81\n" +
            "1, 10, 20, 30, 40";

    // --- Pokemon_Movimientos --- //
    static String movimientos_pokemon = "Placaje, Gruñido, Drenadoras, Látigo Cepa, Polvo Veneno, Hoja Afilada, Desarrollo, Somnífero, Rayo Solar\n" +
            "Placaje, Gruñido, Drenadoras, Látigo Cepa, Polvo Veneno, Hoja Afilada, Desarrollo, Somnífero, Rayo Solar\n" +
            "Placaje, Gruñido, Drenadoras, Látigo Cepa, Polvo Veneno, Hoja Afilada, Desarrollo, Somnífero, Rayo Solar\n" +
            "Gruñido, Arañazo, Ascuas, Malicioso, Furia, Cuchillada, Lanzallamas, Giro Fuego\n" +
            "Gruñido, Arañazo, Ascuas, Malicioso, Furia, Cuchillada, Lanzallamas, Giro Fuego\n" +
            "Arañazo, Gruñido, Malicioso, Ascuas, Furia, Cuchillada, Lanzallamas, Giro Fuego\n" +
            "Látigo, Placaje, Burbuja, Pistola Agua, Mordisco, Refugio, Cabezazo\n" +
            "Placaje, Látigo, Burbuja, Pistola Agua, Mordisco, Refugio, Cabezazo, Hidrobomba\n" +
            "Placaje, Látigo, Pistola Agua, Burbuja, Mordisco, Refugio, Cabezazo, Hidrobomba\n" +
            "Disparo Demora, Placaje\n" +
            "Fortaleza,\n" +
            "Confusión, Polvo Veneno, Paralizador, Somnífero, Supersónico, Remolino, Tornado, Psicorrayo\n" +
            "Picotazo Ven, Disparo Demora\n" +
            "Fortaleza,\n" +
            "Ataque Furia, Foco Energía, Doble Ataque, Furia, Pin Misil\n" +
            "Tornado, Ataque Arena, Ataque Rápido, Remolino, Ataque Ala, Agilidad, Movimiento Espejo\n" +
            "Tornado, Ataque Arena, Ataque Rápido, Remolino, Ataque Ala, Agilidad, Movimiento Espejo\n" +
            "Tornado, Ataque Rápido, Ataque Arena, Remolino, Ataque Ala, Agilidad, Movimiento Espejo\n" +
            "Placaje, Látigo, Ataque Rápido, Hipercolmillo, Foco Energía, Superdiente\n" +
            "Placaje, Látigo, Ataque Rápido, Hipercolmillo, Foco Energía, Superdiente\n" +
            "Gruñido, Picotazo, Malicioso, Ataque Furia, Movimiento Espejo, Pico Taladro, Agilidad\n" +
            "Gruñido, Picotazo, Malicioso, Ataque Furia, Movimiento Espejo, Pico Taladro, Agilidad\n" +
            "Repetición, Malicioso, Picotazo Ven, Mordisco, Deslumbrar, Chirrido, Ácido\n" +
            "Malicioso, Repetición, Picotazo Ven, Mordisco, Deslumbrar, Chirrido, Ácido\n" +
            "Impactrueno, Gruñido, Látigo, Onda Trueno, Ataque Rápido, Doble Equipo, Portazo, Rayo, Agilidad, Trueno\n" +
            "Gruñido, Impactrueno, Onda Trueno\n" +
            "Arañazo, Ataque Arena, Cuchillada, Picotazo Ven, Rapidez, Golpes Furia\n" +
            "Arañazo, Ataque Arena, Cuchillada, Picotazo Ven, Rapidez, Golpes Furia\n" +
            "Gruñido, Placaje, Arañazo, Picotazo Ven, Látigo, Mordisco, Golpes Furia, Doble Patada\n" +
            "Gruñido, Placaje, Arañazo, Picotazo Ven, Látigo, Mordisco, Golpes Furia, Doble Patada\n" +
            "Látigo, Placaje, Golpe Cuerpo, Doble Patada\n" +
            "Malicioso, Placaje, Cornada, Picotazo Ven, Foco Energía, Ataque Furia, Perforador, Doble Patada\n" +
            "Malicioso, Placaje, Cornada, Picotazo Ven, Foco Energía, Ataque Furia, Perforador, Doble Patada\n" +
            "Picotazo Ven, Placaje, Golpe, Cornada,Doble Patada\n" +
            "Destructor, Gruñido, Canto, Doble Bofetón, Reducción, Metrónomo, Rizo Defensa, Pantalla Luz\n" +
            "Reducción, Canto, Doble Bofetón, Metrónomo\n" +
            "Ascuas, Látigo, Ataque Rápido, Rugido, Rayo Confuso, Lanzallamas, Giro Fuego\n" +
            "Ataque Rápido, Rugido, Látigo, Ascuas\n" +
            "Canto, Destructor, Anulación, Rizo Defensa, Doble Bofetón, Descanso, Golpe Cuerpo, Doble Filo\n" +
            "Canto, Doble Bofetón, Rizo Defensa, Anulación\n" +
            "Chupavidas, Supersónico, Mordisco, Rayo Confuso, Ataque Ala, Niebla\n" +
            "Chupavidas, Supersónico, Mordisco, Rayo Confuso, Ataque Ala, Niebla\n" +
            "Absorber, Polvo Veneno, Paralizador, Somnífero, Ácido, Danza Pétalo, Rayo Solar\n" +
            "Absorber, Polvo Veneno, Paralizador, Somnífero, Ácido, Danza Pétalo, Rayo Solar\n" +
            "Ácido, Danza Pétalo, Paralizador, Somnífero, Polvo Veneno\n" +
            "Arañazo, Paralizador, Chupavidas, Espora, Cuchillada, Desarrollo\n" +
            "Arañazo, Paralizador, Chupavidas, Espora, Cuchillada, Desarrollo\n" +
            "Placaje, Anulación, Supersónico, Confusión, Polvo Veneno, Chupavidas, Paralizador, Psicorrayo, Somnífero, Psíquico\n" +
            "Placaje, Anulación, Supersónico, Confusión, Polvo Veneno, Chupavidas, Paralizador, Psicorrayo, Somnífero, Psíquico\n" +
            "Arañazo, Gruñido, Excavar, Ataque Arena, Cuchillada, Terremoto\n" +
            "Arañazo, Gruñido, Excavar, Ataque Arena, Cuchillada, Terremoto\n" +
            "Gruñido, Arañazo, Mordisco, Doble Bofetón, Chirrido, Golpes Furia, Cuchillada\n" +
            "Gruñido, Arañazo, Mordisco, Doble Bofetón, Chirrido, Golpes Furia, Cuchillada\n" +
            "Arañazo, Látigo, Anulación, Confusión, Golpes Furia, Hidrobomba\n" +
            "Arañazo, Látigo, Anulación, Confusión, Golpes Furia, Hidrobomba\n" +
            "Chirrido, Patada Baja, Malicioso, Arañazo, Golpe Kárate, Golpes Furia, Foco Energía, Movimiento Sísmico, Golpe\n" +
            "Chirrido, Patada Baja, Malicioso, Arañazo, Golpe Kárate, Golpes Furia, Foco Energía, Movimiento Sísmico, Golpe\n" +
            "Mordisco, Rugido, Ascuas, Malicioso, Derribo, Agilidad, Lanzallamas\n" +
            "Malicioso, Ascuas, Derribo, Rugido\n" +
            "Burbuja, Hipnosis, Pistola Agua, Doble Bofetón, Golpe Cuerpo, Amnesia, Hidrobomba\n" +
            "Burbuja, Hipnosis, Pistola Agua, Doble Bofetón, Golpe Cuerpo, Amnesia, Hidrobomba\n" +
            "Doble Bofetón, Golpe Cuerpo, Hipnosis, Hidrobomba\n" +
            "Teletransporte,\n" +
            "Kinético, Teletransporte, Confusión, Anulación, Psicorrayo, Recuperación, Psíquico, Reflejo\n" +
            "Kinético, Teletransporte, Confusión, Anulación, Psicorrayo, Recuperación, Psíquico, Reflejo\n" +
            "Golpe Kárate, Patada Baja, Malicioso, Foco Energía, Movimiento Sísmico, Sumisión\n" +
            "Golpe Kárate, Patada Baja, Malicioso, Foco Energía, Movimiento Sísmico, Sumisión\n" +
            "Golpe Kárate, Patada Baja, Malicioso, Foco Energía, Movimiento Sísmico, Sumisión\n" +
            "Desarrollo, Látigo Cepa, Repetición, Polvo Veneno, Somnífero, Paralizador, Ácido, Hoja Afilada, Portazo\n" +
            "Desarrollo, Látigo Cepa, Repetición, Polvo Veneno, Somnífero, Paralizador, Ácido, Hoja Afilada, Portazo\n" +
            "Paralizador, Hoja Afilada, Ácido, Somnífero, Repetición, Polvo Veneno\n" +
            "Ácido, Supersónico, Repetición, Picotazo Ven, Pistola Agua, Restricción, Barrera, Chirrido, Hidrobomba\n" +
            "Ácido, Supersónico, Repetición, Picotazo Ven, Pistola Agua, Restricción, Barrera, Chirrido, Hidrobomba\n" +
            "Placaje, Rizo Defensa, Lanzarrocas, Autodestrucción, Fortaleza, Terremoto, Explosión\n" +
            "Placaje, Rizo Defensa, Lanzarrocas, Autodestrucción, Fortaleza, Terremoto, Explosión\n" +
            "Placaje, Rizo Defensa, Lanzarrocas, Autodestrucción, Fortaleza, Terremoto, Explosión\n" +
            "Ascuas, Látigo, Pisotón, Gruñido, Giro Fuego, Derribo, Agilidad\n" +
            "Ascuas, Látigo, Pisotón, Gruñido, Giro Fuego, Derribo, Agilidad\n" +
            "Confusión, Anulación, Golpe Cabeza, Gruñido, Pistola Agua, Amnesia, Psíquico\n" +
            "Confusión, Anulación, Golpe Cabeza, Gruñido, Pistola Agua, Refugio, Amnesia, Psíquico\n" +
            "Placaje, Bomba Sónica, Impactrueno, Supersónico, Onda Trueno, Rapidez, Chirrido\n" +
            "Placaje, Bomba Sónica, Impactrueno, Supersónico, Onda Trueno, Rapidez, Chirrido\n" +
            "Picotazo, Ataque Arena, Malicioso, Ataque Furia, Danza Espada, Agilidad, Cuchillada\n" +
            "Picotazo, Gruñido, Ataque Furia, Pico Taladro, Furia, Triataque, Agilidad\n" +
            "Picotazo, Gruñido, Ataque Furia, Pico Taladro, Furia, Triataque, Agilidad\n" +
            "Golpe Cabeza, Gruñido, Rayo Aurora, Descanso, Derribo, Rayo Hielo\n" +
            "Golpe Cabeza, Gruñido, Rayo Aurora, Descanso, Derribo, Rayo Hielo\n" +
            "Destructor, Anulación, Gas Venenoso, Reducción, Residuos, Fortaleza, Chirrido, Armadura Ácida\n" +
            "Destructor, Anulación, Gas Venenoso, Reducción, Residuos, Fortaleza, Chirrido, Armadura Ácida\n" +
            "Placaje, Refugio, Supersónico, Tenaza, Rayo Aurora, Malicioso, Rayo Hielo\n" +
            "Refugio, Supersónico, Tenaza, Rayo Aurora, Clavo Cañón\n" +
            "Lengüetazo, Rayo Confuso, Tinieblas, Hipnosis, Comesueños\n" +
            "Rayo Confuso, Tinieblas, Lengüetazo, Hipnosis, Comesueños\n" +
            "Rayo Confuso, Tinieblas, Lengüetazo, Hipnosis, Comesueños\n" +
            "Chirrido, Placaje, Atadura, Lanzarrocas, Furia, Portazo, Fortaleza\n" +
            "Destructor, Hipnosis, Anulación, Confusión, Golpe Cabeza, Gas Venenoso, Psíquico, Meditación\n" +
            "Destructor, Hipnosis, Anulación, Confusión, Golpe Cabeza, Gas Venenoso, Psíquico, Meditación\n" +
            "Burbuja, Malicioso, Agarre, Guillotina, Pisotón, Martillazo, Fortaleza\n" +
            "Burbuja, Malicioso, Agarre, Guillotina, Pisotón, Martillazo, Fortaleza\n" +
            "Chirrido, Placaje, Bomba Sónica, Autodestrucción, Pantalla Luz, Rapidez, Explosión\n" +
            "Chirrido, Placaje, Bomba Sónica, Autodestrucción, Pantalla Luz, Rapidez, Explosión\n" +
            "Bombardeo, Hipnosis, Reflejo, Drenadoras, Paralizador, Polvo Veneno, Rayo Solar, Somnífero\n" +
            "Hipnosis, Bombardeo, Pisotón\n" +
            "Látigo, Golpe Cabeza, Gruñido, Hueso Palo, Malicioso, Foco Energía, Golpe, Huesomerang, Furia\n" +
            "Látigo, Golpe Cabeza, Hueso Palo, Malicioso, Foco Energía, Golpe, Huesomerang, Furia\n" +
            "Meditación, Doble Patada, Patada Giro, Patada Salto, Foco Energía, Patada Salto Alta, Megapatada\n" +
            "Puño Cometa, Agilidad, Puño Fuego, Puño Hielo, Puño Trueno, Megapuño, Contador\n" +
            "Supersónico, Repetición, Pisotón, Anulación, Rizo Defensa, Portazo, Chirrido\n" +
            "Placaje, Polución, Residuos, Pantalla de Humo, Autodestrucción, Niebla, Explosión\n" +
            "Polución, Placaje, Residuos, Pantalla de Humo, Autodestrucción, Niebla, Explosión\n" +
            "Cornada, Pisotón, Látigo, Ataque Furia, Perforador, Malicioso, Derribo\n" +
            "Cornada, Pisotón, Látigo, Ataque Furia, Perforador, Malicioso, Derribo\n" +
            "Látigo, Destructor, Doble Bofetón, Canto, Gruñido, Reducción, Rizo Defensa, Pantalla Luz, Doble Filo\n" +
            "Látigo Cepa, Restricción, Atadura, Absorber, Polvo Veneno, Paralizador, Somnífero, Portazo, Desarrollo\n" +
            "Puño Cometa, Furia, Mordisco, Látigo, Megapuño, Malicioso, Puño Mareo\n" +
            "Burbuja, Pantalla de Humo, Malicioso, Pistola Agua, Agilidad, Hidrobomba\n" +
            "Burbuja, Pantalla de Humo, Malicioso, Pistola Agua, Agilidad, Hidrobomba\n" +
            "Látigo, Picotazo, Supersónico, Cornada, Ataque Furia, Cascada, Perforador, Agilidad\n" +
            "Látigo, Picotazo, Supersónico, Cornada, Ataque Furia, Cascada, Perforador, Agilidad\n" +
            "Placaje, Pistola Agua, Fortaleza, Recuperación, Rapidez, Reducción, Pantalla Luz, Hidrobomba\n" +
            "Placaje, Fortaleza, Pistola Agua\n" +
            "Barrera, Confusión, Pantalla Luz, Doble Bofetón, Meditación, Sustituto\n" +
            "Ataque Rápido, Malicioso, Foco Energía, Doble Equipo, Cuchillada, Danza Espada, Agilidad, Ataque Ala\n" +
            "Beso Amoroso, Destructor, Lengüetazo, Doble Bofetón, Puño Hielo, Golpe Cuerpo, Golpe, Ventisca\n" +
            "Ataque Rápido, Malicioso, Impactrueno, Chirrido, Puño Trueno, Pantalla Luz, Trueno\n" +
            "Ascuas, Malicioso, Rayo Confuso, Puño Fuego, Pantalla de Humo, Polución, Lanzallamas\n" +
            "Atadura, Agarre, Movimiento Sísmico, Guillotina, Foco Energía, Fortaleza, Cuchillada, Danza Espada\n" +
            "Placaje, Pisotón, Látigo, Malicioso, Furia, Derribo\n" +
            "Salpicadura, Placaje\n" +
            "Placaje, Mordisco, Furia Dragón, Malicioso, Hidrobomba, Hiperrayo\n" +
            "Pistola Agua, Gruñido, Canto, Neblina, Golpe Cuerpo, Rayo Confuso, Rayo Hielo, Hidrobomba\n" +
            "Transformación,\n" +
            "Placaje, Ataque Arena, Gruñido, Foco Energía, Ataque Rápido, Látigo, Mordisco, Derribo\n" +
            "Rayo Aurora, Placaje, Pistola Agua, Ataque Rápido, Ataque Arena, Látigo, Mordisco, Armadura Ácida, Niebla, Neblina, Hidrobomba\n" +
            "Placaje, Impactrueno, Ataque Rápido, Ataque Arena, Látigo, Onda Trueno, Doble Patada, Agilidad, Pin Misil, Trueno\n" +
            "Polución, Placaje, Ascuas, Ataque Rápido, Ataque Arena, Látigo, Mordisco, Malicioso, Giro Fuego, Lanzallamas\n" +
            "Conversión, Afilar, Placaje, Psicorrayo, Recuperación, Agilidad, Triataque\n" +
            "Pistola Agua, Refugio, Cornada, Malicioso, Clavo Cañón, Hidrobomba\n" +
            "Pistola Agua, Refugio, Cornada, Malicioso, Clavo Cañón, Hidrobomba\n" +
            "Arañazo, Fortaleza, Absorber, Cuchillada, Malicioso, Hidrobomba\n" +
            "Arañazo, Fortaleza, Absorber, Cuchillada, Malicioso, Hidrobomba\n" +
            "Ataque Ala, Agilidad, Supersónico, Mordisco, Derribo, Hiperrayo\n" +
            "Amnesia, Descanso, Golpe Cabeza, Golpe Cuerpo, Fortaleza, Doble Filo, Hiperrayo\n" +
            "Rayo Hielo, Picotazo, Ventisca, Agilidad, Neblina\n" +
            "Impactrueno, Pico Taladro, Trueno, Agilidad, Pantalla Luz\n" +
            "Picotazo, Giro Fuego, Malicioso, Agilidad, Ataque Aéreo\n" +
            "Malicioso, Repetición, Onda Trueno, Agilidad, Portazo, Furia Dragón, Hiperrayo\n" +
            "Malicioso, Repetición, Onda Trueno, Agilidad, Portazo, Furia Dragón, Hiperrayo\n" +
            "Malicioso, Repetición, Onda Trueno, Agilidad, Portazo, Furia Dragón, Hiperrayo\n" +
            "Anulación, Confusión, Rapidez, Psíquico, Barrera, Recuperación, Neblina, Amnesia\n" +
            "Destructor, Transformación, Megapuño, Metrónomo, Psíquico";

    // --- Objetos --- //
    static ArrayList<ArrayList<String>> objetos_datos = new ArrayList<>(Arrays.asList(
            new ArrayList<>(Arrays.asList("VACIO", "VACIO", "vacio")),
            new ArrayList<>(Arrays.asList("Cinturón Negro", "Al estar equipado en un Pokémon, el cinturón negro aumenta la potencia de sus ataques de tipo lucha en un 10%.", "Black_Belt")),
            new ArrayList<>(Arrays.asList("Gafas de sol", "Al estar equipado en un Pokémon, las gafas de sol aumenta la potencia de sus ataques de tipo siniestro en un 10%.", "Black_Glasses")),
            new ArrayList<>(Arrays.asList("Cinta elección", "Al estar equipada en un Pokémon, la cinta elección aumenta su ataque en un 50%. A cambio, el portador se verá forzado a solo poder utilizar un único movimiento.", "Choice_Band")),
            new ArrayList<>(Arrays.asList("Banda aguante", "Al estar equipada en un Pokémon y si el portador tiene sus PS al máximo, la banda aguante le permite sobrevivir a un movimiento que lo fuese a debilitar (incluyendo movimientos fulminantes), aguantando con 1 PS (incluyendo también a Pokémon que solo tienen 1 PS). Tras esto, la banda aguante se consume.", "focus_Sash")),
            new ArrayList<>(Arrays.asList("Restos", "Al final de cada turno, el Pokémon que lo lleve equipado recuperará la decimosexta parte (1/16) de sus PS máximos.", "Leftovers")),
            new ArrayList<>(Arrays.asList("Baya Ziuela", "Si está equipado en un Pokémon, lo cura de cualquier Problemas de estado si su portador esta Envenenado, Paralizado, Dormido, Quemado, Congelado ó confundido, tras lo cual se consume.", "Lum_Berry")),
            new ArrayList<>(Arrays.asList("Gafas protectoras", "Al estar equipada en un Pokémon, impide que este reciba daño de granizo y tormenta arena y que también sea inmune a movimientos basados en polvos y a la habilidad efecto espora.", "Safety_Googles")),
            new ArrayList<>(Arrays.asList("Cascabel concha", "Tras golpear a un Pokémon con un movimiento de daño directo, el Pokémon que lleve equipado un cascabel concha recuperará 1/8 de los PS causados por dicho movimiento al objetivo.", "Shell_Bell")),
            new ArrayList<>(Arrays.asList("Baya Zidra", "Si está equipada en un Pokémon, la baya Zidra restaura 1/4 PS del portador, activándose cuando estos caen por debajo del 50%. Tras lo cual se consume.", "Sitrus_Berry")),
            new ArrayList<>(Arrays.asList("Arena fina", "Al estar equipada en un Pokémon, la arena fina aumenta la potencia de sus ataques de tipo tierra en un 10%.", "Soft_Sand"))


    ));


    //--- Pokemon_Datos --- //
    static ArrayList<ArrayList<String>> pokemon_datos = new ArrayList<>(Arrays.asList(
            new ArrayList<>(Arrays.asList("Semilla","0,7 m","6,9 kg","♂ y ♀","Espesura","Planta","Veneno","45","49","49","65","65","45","2","16")),
            new ArrayList<>(Arrays.asList("Semilla","1,0 m","13,0 kg","♂ y ♀","Espesura","Planta","Veneno","60","62","63","80","80","60","3","32")),
            new ArrayList<>(Arrays.asList("Semilla","2,0 m","100,0 kg","♂ y ♀","Espesura","Planta","Veneno","80","82","83","100","100","80","null","-")),
            new ArrayList<>(Arrays.asList("Lagartija","0,6 m","8,5 kg","♂ y ♀","Mar llamas","Fuego","-","39","52","43","60","50","65","5","16")),
            new ArrayList<>(Arrays.asList("Llama","1,1 m","19,0 kg","♂ y ♀","Mar llamas","Fuego","-","58","64","58","80","65","80","6","36")),
            new ArrayList<>(Arrays.asList("Llama","1,7 m","90,5 kg","♂ y ♀","Mar llamas","Fuego","Volador","78","84","78","109","85","100","null","-")),
            new ArrayList<>(Arrays.asList("Tortuga","0,5 m","9,0 kg","♂ y ♀","Torrente","Agua","-","44","48","65","50","64","43","8","16")),
            new ArrayList<>(Arrays.asList("Tortuga","1,0 m","22,5 kg","♂ y ♀","Torrente","Agua","-","59","63","80","65","80","58","9","36")),
            new ArrayList<>(Arrays.asList("Tortuga","1,6 m","85,5 kg","♂ y ♀","Torrente","Agua","-","79","83","100","85","105","78","null","-")),
            new ArrayList<>(Arrays.asList("Gusano","0,3 m","2,9 kg","♂ y ♀","Polvo escudo","Bicho","-","45","30","35","20","20","45","11","7")),
            new ArrayList<>(Arrays.asList("Capullo","0,7 m","9,9 kg","♂ y ♀","Muda","Bicho","-","50","20","55","25","25","30","12","10")),
            new ArrayList<>(Arrays.asList("Mariposa","1,1 m","32,0 kg","♂ y ♀","Polvo escudo","Bicho","Volador","60","45","50","90","80","70","null","-")),
            new ArrayList<>(Arrays.asList("Oruga","0,3 m","3,2 kg","♂ y ♀","Punto tóxico","Bicho","Veneno","40","35","30","20","20","50","14","7")),
            new ArrayList<>(Arrays.asList("Capullo","0,6 m","10,0 kg","♂ y ♀","Muda","Bicho","Veneno","45","25","50","25","25","35","15","10")),
            new ArrayList<>(Arrays.asList("Abeja","1,0 m","29,5 kg","♂ y ♀","Enjambre","Bicho","Veneno","65","90","40","45","80","75","null","-")),
            new ArrayList<>(Arrays.asList("Pajarito","0,3 m","1,8 kg","♂ y ♀","Vista lince","Normal","Volador","40","45","40","35","35","56","17","18")),
            new ArrayList<>(Arrays.asList("Pájaro","1,1 m","30,0 kg","♂ y ♀","Vista lince","Normal","Volador","63","60","55","50","50","71","18","36")),
            new ArrayList<>(Arrays.asList("Pájaro","1,5 m","39,5 kg","♂ y ♀","Vista lince","Normal","Volador","83","80","75","70","70","101","null","-")),
            new ArrayList<>(Arrays.asList("Ratón","0,3 m","3,5 kg","♂ y ♀","Fuga","Normal","-","30","56","35","25","35","72","20","20")),
            new ArrayList<>(Arrays.asList("Ratón","0,7 m","18,5 kg","♂ y ♀","Fuga","Normal","-","55","81","60","50","70","97","null","-")),
            new ArrayList<>(Arrays.asList("Pajarito","0,3 m","2,0 kg","♂ y ♀","Vista lince","Normal","Volador","40","60","30","31","31","70","22","20")),
            new ArrayList<>(Arrays.asList("Pájaro","1,2 m","38,0 kg","♂ y ♀","Vista lince","Normal","Volador","65","90","65","61","61","100","null","-")),
            new ArrayList<>(Arrays.asList("Serpiente","2,0 m","6,9 kg","♂ y ♀","Intimidación","Veneno","-","35","60","44","40","54","55","24","22")),
            new ArrayList<>(Arrays.asList("Cobra","3,5 m","65,0 kg","♂ y ♀","Intimidación","Veneno","-","60","85","69","65","79","80","null","-")),
            new ArrayList<>(Arrays.asList("Ratón","0,4 m","6,0 kg","♂ y ♀","Electricidad estática","Electrico","-","35","55","40","50","50","90","26","Piedra Trueno")),
            new ArrayList<>(Arrays.asList("Ratón","0,8 m","30,0 kg","♂ y ♀","Electricidad estática","Electrico","-","60","90","55","90","80","110","null","-")),
            new ArrayList<>(Arrays.asList("Ratón","0,6 m","12,0 kg","♂ y ♀","Velo arena","Tierra","-","50","75","85","20","30","40","28","22")),
            new ArrayList<>(Arrays.asList("Ratón","1,0 m","29,5 kg","♂ y ♀","Velo arena","Tierra","-","75","100","110","45","55","65","null","-")),
            new ArrayList<>(Arrays.asList("Pin veneno","0,4 m","7,0 kg","♀","Punto tóxico","Veneno","-","55","47","52","40","40","41","30","16")),
            new ArrayList<>(Arrays.asList("Pin veneno","0,8 m","20,0 kg","♀","Punto tóxico","Veneno","-","70","62","67","55","55","56","31","Piedra Lunar")),
            new ArrayList<>(Arrays.asList("Broca","1,3 m","60,0 kg","♀","Punto tóxico","Veneno","Tierra","90","92","87","75","85","76","null","-")),
            new ArrayList<>(Arrays.asList("Pin veneno","0,5 m","9,0 kg","♂","Punto tóxico","Veneno","-","46","57","40","40","40","50","33","16")),
            new ArrayList<>(Arrays.asList("Pin veneno","0,9 m","19,5 kg","♂","Punto tóxico","Veneno","-","61","72","57","55","55","65","34","Piedra Lunar")),
            new ArrayList<>(Arrays.asList("Broca","1,4 m","62,0 kg","♂","Punto tóxico","Veneno","Tierra","81","102","77","85","75","85","null","-")),
            new ArrayList<>(Arrays.asList("Hada","0,6 m","7,5 kg","♀","Gran encanto","Hada","-","70","45","48","60","65","35","36","Piedra Lunar")),
            new ArrayList<>(Arrays.asList("Hada","1,3 m","40,0 kg","♀","Gran encanto","Hada","-","95","70","73","85","90","60","null","-")),
            new ArrayList<>(Arrays.asList("Zorro","0,6 m","9,9 kg","♂ y ♀","Absorbe fuego","Fuego","-","38","41","40","50","65","65","38","Piedra Fuego")),
            new ArrayList<>(Arrays.asList("Zorro","1,1 m","19,9 kg","♂ y ♀","Absorbe fuego","Fuego","-","73","76","75","81","100","100","null","-")),
            new ArrayList<>(Arrays.asList("Globo","0,5 m","5,5 kg","♀","Gran encanto","Normal","Hada","115","45","20","45","25","20","40","Piedra Lunar")),
            new ArrayList<>(Arrays.asList("Globo","1,0 m","12,0 kg","♀","Gran encanto","Normal","Hada","140","70","45","85","50","45","null","-")),
            new ArrayList<>(Arrays.asList("Murciélago","0,8 m","7,5 kg","♂ y ♀","Fuga","Veneno","Volador","40","45","35","30","40","55","42","22")),
            new ArrayList<>(Arrays.asList("Murciélago","1,6 m","55,0 kg","♂ y ♀","Fuga","Veneno","Volador","75","80","70","65","75","90","null","-")),
            new ArrayList<>(Arrays.asList("Hierba","0,5 m","5,4 kg","♂ y ♀","Clorofila","Planta","Veneno","45","50","55","75","65","30","44","21")),
            new ArrayList<>(Arrays.asList("Hierba","0,8 m","8,6 kg","♂ y ♀","Clorofila","Planta","Veneno","60","65","70","85","75","40","45","Piedra Hoja")),
            new ArrayList<>(Arrays.asList("Flor","1,2 m","18,6 kg","♂ y ♀","Clorofila","Planta","Veneno","75","80","85","100","90","50","null","-")),
            new ArrayList<>(Arrays.asList("Hongo","0,3 m","5,4 kg","♂ y ♀","Humedad","Bicho","Planta","35","70","55","45","55","25","47","24")),
            new ArrayList<>(Arrays.asList("Hongo","1,0 m","29,5 kg","♂ y ♀","Humedad","Bicho","Planta","60","95","80","60","80","30","null","-")),
            new ArrayList<>(Arrays.asList("Insecto","1,0 m","30,0 kg","♂ y ♀","Ojo compuesto","Bicho","Veneno","60","55","50","40","55","45","49","31")),
            new ArrayList<>(Arrays.asList("Polilla","1,5 m","12,5 kg","♂ y ♀","Polvo escudo","Bicho","Veneno","70","65","60","90","75","90","null","-")),
            new ArrayList<>(Arrays.asList("Topo","0,2 m","0,8 kg","♂ y ♀","Velo arena","Tierra","-","10","55","25","35","45","95","51","26")),
            new ArrayList<>(Arrays.asList("Topo","0,7 m","33,3 kg","♂ y ♀","Velo arena","Tierra","-","35","100","50","50","70","120","null","-")),
            new ArrayList<>(Arrays.asList("Gatito","0,4 m","4,2 kg","♂ y ♀","Recogida","Normal","-","40","45","35","40","40","90","53","28")),
            new ArrayList<>(Arrays.asList("Gato","1,0 m","32,0 kg","♂ y ♀","Flexibilidad","Normal","-","65","70","60","65","65","115","null","-")),
            new ArrayList<>(Arrays.asList("Pato","0,8 m","19,6 kg","♂ y ♀","Nado rápido","Agua","-","50","52","48","65","50","55","55","33")),
            new ArrayList<>(Arrays.asList("Pato","1,7 m","76,6 kg","♂ y ♀","Nado rápido","Agua","-","80","82","78","95","80","85","null","-")),
            new ArrayList<>(Arrays.asList("Cerdo","0,5 m","28,0 kg","♂ y ♀","Espíritu vital","Lucha","-","40","80","35","35","45","70","57","28")),
            new ArrayList<>(Arrays.asList("Cerdo","1,0 m","32,0 kg","♂ y ♀","Espíritu vital","Lucha","-","65","105","60","60","70","95","null","-")),
            new ArrayList<>(Arrays.asList("Perro","0,7 m","19,0 kg","♂ y ♀","Intimidación","Fuego","-","55","70","45","70","50","60","59","Piedra Fuego")),
            new ArrayList<>(Arrays.asList("Leyenda","1,9 m","155,0 kg","♂ y ♀","Intimidación","Fuego","-","90","110","80","100","80","95","null","-")),
            new ArrayList<>(Arrays.asList("Renacuajo","0,6 m","12,4 kg","♂ y ♀","Absorbe agua","Agua","-","40","50","40","40","40","90","61","25")),
            new ArrayList<>(Arrays.asList("Renacuajo","1,0 m","20,0 kg","♂ y ♀","Absorbe agua","Agua","-","65","65","65","50","50","90","62","Piedra Agua")),
            new ArrayList<>(Arrays.asList("Renacuajo","1,3 m","54,0 kg","♂ y ♀","Absorbe agua","Agua","Lucha","90","85","95","70","90","70","null","-")),
            new ArrayList<>(Arrays.asList("Psi","0,9 m","19,5 kg","♂ y ♀","Sincronía","Psiquico","-","25","20","15","105","55","90","64","16")),
            new ArrayList<>(Arrays.asList("Psi","1,3 m","56,5 kg","♂ y ♀","Sincronía","Psiquico","-","40","35","30","120","70","105","65","Intercambio")),
            new ArrayList<>(Arrays.asList("Psi","1,5 m","48,0 kg","♂ y ♀","Sincronía","Psiquico","-","55","50","45","135","85","120","null","-")),
            new ArrayList<>(Arrays.asList("Superpoder","0,8 m","19,5 kg","♂ y ♀","Agallas","Lucha","-","70","80","50","35","35","35","67","28")),
            new ArrayList<>(Arrays.asList("Superpoder","1.5 m","70.5 kg","♂ y ♀","Agallas o Indefenso","Lucha","-","80","100","70","50","60","45","68","Intercambio")),
            new ArrayList<>(Arrays.asList("Superpoder","1.6 m","130.0 kg","♂ y ♀","Agallas o Indefenso","Lucha","-","90","130","80","65","85","55","null","-")),
            new ArrayList<>(Arrays.asList("Planta","0.7 m","4.0 kg","♂ y ♀","Clorofila o Allanamiento","Planta","Veneno","50","75","35","70","30","40","70","21")),
            new ArrayList<>(Arrays.asList("Planta","1.0 m","6.4 kg","♂ y ♀","Clorofila o Allanamiento","Planta","Veneno","65","90","50","85","45","55","71","Piedra Hoja")),
            new ArrayList<>(Arrays.asList("Planta","1.7 m","15.5 kg","♂ y ♀","Clorofila o Allanamiento","Planta","Veneno","80","105","65","100","70","70","null","-")),
            new ArrayList<>(Arrays.asList("Medusa","0.9 m","45.5 kg","♂ y ♀","Cuerpo Líquido o Fuga","Agua","Veneno","40","40","35","50","100","70","73","30")),
            new ArrayList<>(Arrays.asList("Medusa","1.6 m","55.0 kg","♂ y ♀","Cuerpo Líquido o Fuga","Agua","Veneno","80","70","65","80","120","100","null","-")),
            new ArrayList<>(Arrays.asList("Roca","0.4 m","20.0 kg","♂ y ♀","Cabeza Roca o Robustez","Roca","Tierra","40","80","100","30","30","20","75","25")),
            new ArrayList<>(Arrays.asList("Roca","1.0 m","105.0 kg","♂ y ♀","Cabeza Roca o Robustez","Roca","Tierra","55","95","115","45","45","35","76","Intercambio")),
            new ArrayList<>(Arrays.asList("Roca","1.4 m","300.0 kg","♂ y ♀","Cabeza Roca o Robustez","Roca","Tierra","80","110","130","55","65","45","null","-")),
            new ArrayList<>(Arrays.asList("Fuego","1.0 m","30.0 kg","♂ y ♀","Fuga o Absorbe Fuego","Fuego","-","50","85","55","65","65","90","78","40")),
            new ArrayList<>(Arrays.asList("Fuego","1.7 m","95.0 kg","♂ y ♀","Fuga o Absorbe Fuego","Fuego","-","65","100","70","80","80","105","null","-")),
            new ArrayList<>(Arrays.asList("Atontado","1.2 m","36.0 kg","♂ y ♀","Despiste o Nado Rápido","Agua","Psiquico","90","65","65","40","40","15","80","37")),
            new ArrayList<>(Arrays.asList("Hermitaño","1.6 m","78.5 kg","♂ y ♀","Despiste o Nado Rápido","Agua","Psiquico","95","75","110","100","80","30","null","-")),
            new ArrayList<>(Arrays.asList("Imán","0.3 m","6.0 kg","Sin género","Imán o Robustez","Electrico","Acero","25","35","70","95","55","45","82","30")),
            new ArrayList<>(Arrays.asList("Imán","1.0 m","60.0 kg","Sin género","Imán o Robustez","Electrico","Acero","50","60","95","120","70","70","null","-")),
            new ArrayList<>(Arrays.asList("Pato Salvaje","0.8 m","15.0 kg","♂ y ♀","Vista Lince o Ritmo Propio","Normal","Volador","52","65","55","58","62","60","null","-")),
            new ArrayList<>(Arrays.asList("Ave","1.4 m","39.2 kg","♂ y ♀","Fuga o Agallas","Normal","Volador","35","85","45","35","35","75","85","31")),
            new ArrayList<>(Arrays.asList("Ave","1.8 m","85.2 kg","♂ y ♀","Fuga o Agallas","Normal","Volador","60","110","70","60","60","100","null","-")),
            new ArrayList<>(Arrays.asList("Lobuna","1.1 m","90.0 kg","♂ y ♀","Sebo o Humedad","Agua","-","65","45","55","45","70","45","87","34")),
            new ArrayList<>(Arrays.asList("Mariscos","1.7 m","120.0 kg","♂ y ♀","Sebo o Humedad","Agua","Hielo","90","70","80","70","95","70","null","-")),
            new ArrayList<>(Arrays.asList("Suciedad","0.9 m","30.0 kg","♂ y ♀","Fuga o Viscosidad","Veneno","-","80","80","50","40","50","25","89","38")),
            new ArrayList<>(Arrays.asList("Lodo","1.2 m","30.0 kg","♂ y ♀","Fuga o Viscosidad","Veneno","-","105","105","75","65","100","50","null","-")),
            new ArrayList<>(Arrays.asList("Bivalvo","0.3 m","4.0 kg","♂ y ♀","Caparazón o Entusiasmo","Agua","-","30","65","100","45","25","40","91","Piedra Agua")),
            new ArrayList<>(Arrays.asList("Bivalvo","1.5 m","132.5 kg","♂ y ♀","Caparazón o Entusiasmo","Agua","Hielo","50","95","180","85","45","70","null","-")),
            new ArrayList<>(Arrays.asList("Gas Venenoso","1.3 m","0.1 kg","Sin género","Levitación","Fantasma","Veneno","30","35","30","100","35","80","93","25")),
            new ArrayList<>(Arrays.asList("Gas Venenoso","1.6 m","0.1 kg","Sin género","Levitación","Fantasma","Veneno","45","50","45","115","55","95","94","Intercambio")),
            new ArrayList<>(Arrays.asList("Sombra","1.5 m","40.5 kg","Sin género","Levitación","Fantasma","Veneno","60","65","60","130","75","110","null","-")),
            new ArrayList<>(Arrays.asList("Serpiente Roca","8.8 m","210.0 kg","♂ y ♀","Cabeza Roca o Robustez","Roca","Tierra","35","45","160","30","45","70","null","-")),
            new ArrayList<>(Arrays.asList("Hipnosis","1.0 m","32.4 kg","♂ y ♀","Insomnio o Cacheo","Psiquico","-","60","48","45","43","90","42","97","26")),
            new ArrayList<>(Arrays.asList("Hipnosis","1.6 m","75.6 kg","♂ y ♀","Insomnio o Cacheo","Psiquico","-","85","73","70","73","115","67","null","-")),
            new ArrayList<>(Arrays.asList("Cangrejo","0.4 m","6.5 kg","♂ y ♀","Caparazón o Potencia","Agua","-","30","105","90","25","25","50","99","28")),
            new ArrayList<>(Arrays.asList("Tenaza","1.3 m","60.0 kg","♂ y ♀","Caparazón o Potencia","Agua","-","55","130","115","50","50","75","null","-")),
            new ArrayList<>(Arrays.asList("Bola","0.5 m","10.4 kg","Sin género","Electricidad Estática o Explo. Final","Electrico","-","40","30","50","55","55","100","101","30")),
            new ArrayList<>(Arrays.asList("Bola","1.2 m","66.6 kg","Sin género","Electricidad Estática o Explo. Final","Electrico","-","60","50","70","80","80","150","null","-")),
            new ArrayList<>(Arrays.asList("Huevo","0.4 m","2.5 kg","Sin género","Clorofila o Cosecha","Planta","Psiquico","60","40","80","60","45","40","103","Piedra Hoja")),
            new ArrayList<>(Arrays.asList("Coco","2.0 m","120.0 kg","♂ y ♀","Clorofila o Cosecha","Planta","Psiquico","95","95","85","125","65","55","null","-")),
            new ArrayList<>(Arrays.asList("Solitario","0.4 m","6.5 kg","♂ y ♀","Cabeza Roca o Pararrayos","Tierra","-","50","50","95","40","50","35","105","28")),
            new ArrayList<>(Arrays.asList("Hueso","1.0 m","45.0 kg","♂ y ♀","Cabeza Roca o Pararrayos","Tierra","-","60","80","110","50","80","45","null","-")),
            new ArrayList<>(Arrays.asList("Pata","1.5 m","49.8 kg","♂ y ♀","Flexibilidad o Indefenso","Lucha","-","50","120","53","35","110","87","null","-")),
            new ArrayList<>(Arrays.asList("Pata","1.4 m","50.2 kg","♂ y ♀","Puño Férreo o Indefenso","Lucha","-","50","105","79","35","110","76","null","-")),
            new ArrayList<>(Arrays.asList("Lengua","1.2 m","65.5 kg","♂ y ♀","Viscosidad o Ritmo Propio","Normal","-","90","55","75","60","75","30","null","-")),
            new ArrayList<>(Arrays.asList("Gas Venenoso","0.6 m","1.0 kg","♂ y ♀","Levitación o Fuga","Veneno","-","40","65","95","60","45","35","110","35")),
            new ArrayList<>(Arrays.asList("Gas Venenoso","1.2 m","9.5 kg","♂ y ♀","Levitación o Fuga","Veneno","-","65","90","120","85","70","60","null","-")),
            new ArrayList<>(Arrays.asList("Espolón","1.0 m","115.0 kg","♂ y ♀","Pararrayos o Roca Sólida","Tierra","Roca","80","85","95","30","30","25","112","42")),
            new ArrayList<>(Arrays.asList("Taladro","1.9 m","120.0 kg","♂ y ♀","Pararrayos o Roca Sólida","Tierra","Roca","105","130","120","45","45","40","null","-")),
            new ArrayList<>(Arrays.asList("Huevo","1.1 m","34.6 kg","♀","Cura Natural o Cura Parda","Normal","-","250","5","5","35","105","50","null","-")),
            new ArrayList<>(Arrays.asList("Enredo","1.0 m","35.0 kg","♂ y ♀","Clorofila o Cura Natural","Planta","-","65","55","115","100","40","60","null","-")),
            new ArrayList<>(Arrays.asList("Madre","2.2 m","80.0 kg","♀","Madre Cautiva o Competitivo","Normal","-","105","95","80","40","80","90","null","-")),
            new ArrayList<>(Arrays.asList("Dragón","0.4 m","8.0 kg","♂ y ♀","Nado Rápido o Francotirador","Agua","-","30","40","70","70","25","60","117","32")),
            new ArrayList<>(Arrays.asList("Dragón","1.2 m","25.0 kg","♂ y ♀","Nado Rápido o Francotirador","Agua","-","55","65","95","95","45","85","null","-")),
            new ArrayList<>(Arrays.asList("Pez","0.6 m","15.0 kg","♂ y ♀","Nado Rápido / Sebo","Agua","-","45","67","60","35","50","63","119","33")),
            new ArrayList<>(Arrays.asList("Pez","1.3 m","39.0 kg","♂ y ♀","Nado Rápido / Sebo","Agua","-","80","92","65","65","80","68","null","-")),
            new ArrayList<>(Arrays.asList("Estrella","0.8 m","34.5 kg","sin género","Cuerpo Puro / Filtro","Agua","-","30","45","55","70","55","85","121","Piedra Agua")),
            new ArrayList<>(Arrays.asList("Mística","1.1 m","80.0 kg","sin género","Cuerpo Puro / Filtro","Agua","Psiquico","60","75","85","100","85","115","null","-")),
            new ArrayList<>(Arrays.asList("Barrera","1.3 m","54.5 kg","♂ y ♀","Vista Lince / Filtro","Psiquico","Hada","40","45","65","100","120","90","null","-")),
            new ArrayList<>(Arrays.asList("Mantis","1.5 m","56.0 kg","♂ y ♀","Enjambre / Impulso","Bicho","Volador","70","110","80","55","80","105","null","-")),
            new ArrayList<>(Arrays.asList("Humanoide","1.4 m","40.6 kg","♀","Despiste / Antiaura","Hielo","Psiquico","65","50","35","115","95","95","null","-")),
            new ArrayList<>(Arrays.asList("Eléctrico","1.1 m","30.0 kg","♂ y ♀","Electricidad Estática / Espejo Mágico","Electrico","-","65","83","57","95","85","105","null","-")),
            new ArrayList<>(Arrays.asList("Lava","1.3 m","44.5 kg","♂ y ♀","Cuerpo Llama / Espejo Mágico","Fuego","-","65","95","57","100","85","93","null","-")),
            new ArrayList<>(Arrays.asList("Escarabajo","1.5 m","55.0 kg","♂ y ♀","Corte Fuerte / Autoestima","Bicho","-","65","125","100","55","70","85","null","-")),
            new ArrayList<>(Arrays.asList("Toro","1.4 m","88.4 kg","♂","Espíritu Vital / Fuga","Normal","-","75","100","95","40","70","110","null","-")),
            new ArrayList<>(Arrays.asList("Pez","0.9 m","10.0 kg","♂ y ♀","Nado Rápido / Rompesuelos","Agua","-","20","10","55","15","20","80","130","20")),
            new ArrayList<>(Arrays.asList("Atrocidad","6.5 m","235.0 kg","♂ y ♀","Intimidación / Potencia","Agua","Volador","95","125","79","60","100","81","null","-")),
            new ArrayList<>(Arrays.asList("Transporte","2.5 m","220.0 kg","♂ y ♀","Absor. Agua / Caparazón","Agua","Hielo","130","85","80","85","95","60","null","-")),
            new ArrayList<>(Arrays.asList("Transformación","0.3 m","4.0 kg","sin género","Limonada / Imán","Normal","-","48","48","48","48","48","48","null","-")),
            new ArrayList<>(Arrays.asList("Evolución","0.3 m","6.5 kg","♂ y ♀","Fuga / Anticipación","Normal","-","55","55","50","45","65","55","null","Eevee")),
            new ArrayList<>(Arrays.asList("Burbuja","1.0 m","29.0 kg","♂ y ♀","Absor. Agua / Hidratación","Agua","-","130","65","60","110","95","65","null","-")),
            new ArrayList<>(Arrays.asList("Relámpago","0.8 m","24.5 kg","♂ y ♀","Electricidad Estática / Pararrayos","Electrico","-","65","65","60","110","95","130","null","-")),
            new ArrayList<>(Arrays.asList("Llama","0.9 m","25.0 kg","♂ y ♀","Cuerpo Llama / Gula","Fuego","-","65","130","60","95","110","65","null","-")),
            new ArrayList<>(Arrays.asList("Virtual","0.8 m","36.5 kg","sin género","Rastro / Aclimatación","Normal","-","65","60","70","85","75","40","null","-")),
            new ArrayList<>(Arrays.asList("Espiral","0.4 m","7.5 kg","♂ y ♀","Cabeza Roca / Caparazón Frágil","Roca","Agua","35","40","100","90","55","35","139","40")),
            new ArrayList<>(Arrays.asList("Espiral","1.0 m","35.0 kg","♂ y ♀","Cabeza Roca / Caparazón Frágil","Roca","Agua","70","60","125","115","70","55","null","-")),
            new ArrayList<>(Arrays.asList("Concha","0.5 m","11.5 kg","♂ y ♀","Cabeza Roca / Armadura Frágil","Roca","Agua","30","80","90","55","45","55","141","40")),
            new ArrayList<>(Arrays.asList("Caparazón","1.3 m","40.5 kg","♂ y ♀","Cabeza Roca / Armadura Frágil","Roca","Agua","60","115","105","65","70","80","null","-")),
            new ArrayList<>(Arrays.asList("Fósil","1.8 m","59.0 kg","♂ y ♀","Cabeza Roca / Presión","Roca","Volador","80","105","65","60","75","130","null","-")),
            new ArrayList<>(Arrays.asList("Dormir","2.1 m","460.0 kg","♂ y ♀","Gula / Inmunidad","Normal","-","160","110","65","65","110","30","null","-")),
            new ArrayList<>(Arrays.asList("Congelación","1.7 m","55.4 kg","sin género","Presión / Cálculo Final","Hielo","Volador","90","85","100","95","125","85","null","-")),
            new ArrayList<>(Arrays.asList("Eléctrico","1.6 m","52.6 kg","sin género","Presión / Pararrayos","Electrico","Volador","90","90","85","125","90","100","null","-")),
            new ArrayList<>(Arrays.asList("Llama","2.0 m","60.0 kg","sin género","Presión / Roca Sólida","Fuego","Volador","90","100","90","125","85","90","null","-")),
            new ArrayList<>(Arrays.asList("Dragón","1.8 m","3.3 kg","♂ y ♀","Enchufe / Entusiasmo","Dragon","-","41","64","45","50","50","50","148","30")),
            new ArrayList<>(Arrays.asList("Dragón","4.0 m","16.5 kg","♂ y ♀","Enchufe / Entusiasmo","Dragon","-","61","84","65","70","70","70","149","55")),
            new ArrayList<>(Arrays.asList("Dragón","2.2 m","210.0 kg","♂ y ♀","Enchufe / Multitipo","Dragon","Volador","91","134","95","100","100","80","null","-")),
            new ArrayList<>(Arrays.asList("Genético","2.0 m","122.0 kg","Sin género","Presión / Nerviosismo","Psiquico","-","106","110","90","154","90","130","null","-")),
            new ArrayList<>(Arrays.asList("Nuevo","0.4 m","4.0 kg","Sin género","Sincronía","Psiquico","-","100","100","100","100","100","100","null","-"))

    ));

    // --- Descripciones --- //
    static ArrayList<ArrayList<String>> movimientos = new ArrayList<>(Arrays.asList(
            new ArrayList<>(Arrays.asList("Burbuja", "Un chorro de burbujas que puede reducir la velocidad del oponente", "Agua", "40", "100")),
            new ArrayList<>(Arrays.asList("Cascada", "Un ataque de agua que puede hacer que el oponente retroceda.", "Agua", "80", "100")),
            new ArrayList<>(Arrays.asList("Hidrobomba", "Un potente chorro de agua lanzado con gran fuerza.", "Agua", "110", "80")),
            new ArrayList<>(Arrays.asList("Martillazo", "Un ataque poderoso que puede hacer que el oponente retroceda.", "Agua", "100", "75")),
            new ArrayList<>(Arrays.asList("Pistola Agua", "Un chorro de agua dirigido al oponente.", "Agua", "40", "100")),
            new ArrayList<>(Arrays.asList("Rayo Burbuja", "Un chorro de burbujas que puede reducir la velocidad del oponente.", "Agua", "65", "100")),
            new ArrayList<>(Arrays.asList("Refugio", "El usuario se protege, aumentando su defensa y evitando todos los efectos secundarios.", "Normal", "0", "0")),
            new ArrayList<>(Arrays.asList("Surf", "Un gran movimiento de agua que afecta a todos los Pokémon en el campo de batalla.", "Agua", "90", "100")),
            new ArrayList<>(Arrays.asList("Tenaza", "Un ataque de dos turnos. Atrapa al oponente en el primer turno y ataca en el segundo.", "Agua", "35", "85")),
            new ArrayList<>(Arrays.asList("Chupavidas", "El usuario absorbe la energía del oponente, recuperándose en el proceso.", "Planta", "20", "100")),
            new ArrayList<>(Arrays.asList("Disparo Demora", "Un ataque que reduce la velocidad del oponente.", "Bicho", "0", "55")),
            new ArrayList<>(Arrays.asList("Doble Ataque", "Un rápido ataque de dos golpes.", "Normal", "35", "100")),
            new ArrayList<>(Arrays.asList("Pin Misil", "Lanza al oponente con una lluvia de púas afiladas.", "Bicho", "14 (puede golpear de 2 a 5 veces)", "85")),
            new ArrayList<>(Arrays.asList("Furia Dragón", "Ataque furioso de tipo dragón que puede durar de 2 a 3 turnos.", "Dragon", "120", "100")),
            new ArrayList<>(Arrays.asList("Impactrueno", "Ataque eléctrico que puede paralizar al oponente.", "Electrico", "30", "100")),
            new ArrayList<>(Arrays.asList("Onda Trueno", "Ataque eléctrico que puede paralizar al oponente.", "Electrico", "0", "90")),
            new ArrayList<>(Arrays.asList("Puño Trueno", "Puñetazo cargado de energía eléctrica que puede paralizar al oponente.", "Electrico", "75", "100")),
            new ArrayList<>(Arrays.asList("Rayo", "Poderoso rayo eléctrico que puede paralizar al oponente.", "Electrico", "90", "100")),
            new ArrayList<>(Arrays.asList("Trueno", "Potente ataque eléctrico que puede paralizar al oponente. Tiene mayor precisión bajo la lluvia.", "Electrico", "110", "70")),
            new ArrayList<>(Arrays.asList("Lengüetazo", "Ataque de lengüetazo que puede paralizar al oponente.", "Normal", "30", "100")),
            new ArrayList<>(Arrays.asList("Rayo Confuso", "Rayo que puede confundir al oponente.", "Electrico", "50", "100")),
            new ArrayList<>(Arrays.asList("Tinieblas", "Ataque oscuro que puede reducir la precisión del oponente.", "Siniestro", "65", "100")),
            new ArrayList<>(Arrays.asList("Ascuas", "Ataque de fuego leve que puede quemar al oponente.", "Fuego", "40", "100")),
            new ArrayList<>(Arrays.asList("Giro Fuego", "Ataque de fuego que golpea al oponente durante varios turnos.", "Fuego", "35", "85")),
            new ArrayList<>(Arrays.asList("Lanzallamas", "Potente chorro de fuego que puede quemar al oponente.", "Fuego", "90", "100")),
            new ArrayList<>(Arrays.asList("Llamarada", "Intenso ataque de fuego que puede quemar al oponente.", "Fuego", "110", "85")),
            new ArrayList<>(Arrays.asList("Puño Fuego", "Puñetazo cargado de fuego que puede quemar al oponente.", "Fuego", "75", "100")),
            new ArrayList<>(Arrays.asList("Neblina", "Genera una densa neblina que protege al usuario de cambios en estadísticas y efectos secundarios.", "Hielo", "0", "0")),
            new ArrayList<>(Arrays.asList("Niebla", "Crea una niebla que protege al usuario de cambios en estadísticas y efectos secundarios.", "Hielo", "0", "0")),
            new ArrayList<>(Arrays.asList("Puño Hielo", "Puñetazo cargado de hielo que puede congelar al oponente.", "Hielo", "75", "100")),
            new ArrayList<>(Arrays.asList("Rayo Aurora", "Rayo de luz que puede reducir la precisión del oponente.", "Hielo", "65", "100")),
            new ArrayList<>(Arrays.asList("Rayo Hielo", "Rayo de hielo que puede congelar al oponente.", "Hielo", "90", "100")),
            new ArrayList<>(Arrays.asList("Ventisca", "Tormenta de hielo que puede congelar al oponente.", "Hielo", "110", "70")),
            new ArrayList<>(Arrays.asList("Contraataque", "Contraataque físico que duplica el daño sufrido por el oponente.", "Lucha", "Variable", "100")),
            new ArrayList<>(Arrays.asList("Doble Patada", "Rápidas patadas de dos golpes.", "Lucha", "30 (por cada golpe)", "100")),
            new ArrayList<>(Arrays.asList("Golpe Kárate", "Potente golpe de artes marciales.", "Lucha", "50", "100")),
            new ArrayList<>(Arrays.asList("Patada Baja", "Fuerte patada baja que puede hacer que el oponente retroceda.", "Lucha", "50", "90")),
            new ArrayList<>(Arrays.asList("Patada Giro", "Potente patada giratoria que puede hacer que el oponente retroceda.", "Lucha", "0", "70")),
            new ArrayList<>(Arrays.asList("Patada Salto", "Patada que usa el peso del cuerpo del usuario.", "Lucha", "60", "100")),
            new ArrayList<>(Arrays.asList("Patada Salto Alta", "Fuerte patada saltando que puede hacer que el oponente retroceda.", "Lucha", "0", "90")),
            new ArrayList<>(Arrays.asList("Movimiento Sísmico", "Ataque sísmico que no se ve afectado por la defensa del oponente.", "Lucha", "0", "100")),
            new ArrayList<>(Arrays.asList("Sumisión", "Potente ataque de cuerpo a cuerpo que inflige daño al usuario.", "Lucha", "80", "80")),
            new ArrayList<>(Arrays.asList("Afilar", "El usuario afila sus garras, aumentando su Ataque.", "Normal", "0", "0")),
            new ArrayList<>(Arrays.asList("Agarre", "Agarra al oponente y lo daña durante varios turnos.", "Normal", "15 (puede golpear de 2 a 5 veces)", "75")),
            new ArrayList<>(Arrays.asList("Anulación", "Anula el último ataque del oponente.", "Normal", "0", "0")),
            new ArrayList<>(Arrays.asList("Arañazo", "Ataque de garra simple.", "Normal", "40", "100")),
            new ArrayList<>(Arrays.asList("Atadura", "Ataque que atrapa y daña al oponente durante varios turnos.", "Normal", "15 (puede golpear de 2 a 5 veces)", "85")),
            new ArrayList<>(Arrays.asList("Ataque Furia", "Ataque de golpes rápidos.", "Normal", "15 (puede golpear de 2 a 5 veces)", "85")),
            new ArrayList<>(Arrays.asList("Ataque Rápido", "Ataque muy rápido que golpea antes que la mayoría de los movimientos.", "Normal", "40", "100")),
            new ArrayList<>(Arrays.asList("Atizar", "Potente golpe que puede hacer retroceder al oponente.", "Normal", "70", "100")),
            new ArrayList<>(Arrays.asList("Autodestrucción", "Potente ataque que inflige daño al usuario.", "Normal", "200", "100")),
            new ArrayList<>(Arrays.asList("Beso Amoroso", "Emite un tierno beso que puede hacer que el oponente se enamore.", "Hada", "30", "75")),
            new ArrayList<>(Arrays.asList("Bomba Huevo", "Lanza huevos explosivos al oponente.", "Normal", "100", "75")),
            new ArrayList<>(Arrays.asList("Bomba Sónica", "Explosión sónica que puede hacer retroceder al oponente.", "Normal", "90", "100")),
            new ArrayList<>(Arrays.asList("Bombardeo", "Ataque de proyectiles que golpea al oponente durante varios turnos.", "Normal", "20 (puede golpear de 2 a 5 veces)", "85")),
            new ArrayList<>(Arrays.asList("Cabezazo", "Golpea al oponente con la cabeza.", "Normal", "70", "100")),
            new ArrayList<>(Arrays.asList("Canto", "Canto que induce al sueño al oponente.", "Normal", "0", "55")),
            new ArrayList<>(Arrays.asList("Chirrido", "Chillido agudo que reduce la defensa del oponente.", "Normal", "0", "85")),
            new ArrayList<>(Arrays.asList("Clavo Cañón", "Lanza clavos al oponente.", "Acero", "50", "100")),
            new ArrayList<>(Arrays.asList("Constricción", "Constricción que reduce la velocidad del oponente.", "Normal", "10", "100")),
            new ArrayList<>(Arrays.asList("Conversión", "Cambia el tipo del usuario al del último ataque recibido.", "Normal", "0", "0")),
            new ArrayList<>(Arrays.asList("Cornada", "Cornada fuerte que puede hacer retroceder al oponente.", "Normal", "65", "100")),
            new ArrayList<>(Arrays.asList("Corte", "Corte con garras o cuchillas.", "Normal", "50", "95")),
            new ArrayList<>(Arrays.asList("Cuchillada", "Ataque de cuchilla que puede hacer retroceder al oponente.", "Normal", "70", "100")),
            new ArrayList<>(Arrays.asList("Danza Espada", "Danza que afila las garras del usuario, aumentando su Ataque.", "Normal", "0", "0")),
            new ArrayList<>(Arrays.asList("Derribo", "Ataque que inflige daño al usuario al impactar.", "Normal", "90", "85")),
            new ArrayList<>(Arrays.asList("Desarrollo", "Aumenta el Ataque y la Defensa del usuario.", "Normal", "0", "0")),
            new ArrayList<>(Arrays.asList("Deslumbrar", "Deslumbra al oponente, reduciendo su precisión.", "Normal", "0", "100")),
            new ArrayList<>(Arrays.asList("Destello", "Destella luz que reduce la precisión del oponente.", "Normal", "0", "100")),
            new ArrayList<>(Arrays.asList("Destructor", "Ataque de golpe directo que puede hacer retroceder al oponente.", "Normal", "50", "100")),
            new ArrayList<>(Arrays.asList("Día De Pago", "El usuario recibe dinero después de usar este movimiento si ha derrotado a un oponente.", "Normal", "40", "100")),
            new ArrayList<>(Arrays.asList("Doble Bofetón", "Golpea al oponente con una serie de bofetadas rápidas.", "Normal", "15 (puede golpear de 2 a 5 veces)", "85")),
            new ArrayList<>(Arrays.asList("Doble Equipo", "Crea duplicados ilusorios del usuario para aumentar la evasión.", "Normal", "0", "0")),
            new ArrayList<>(Arrays.asList("Doble Filo", "Ataque de carga total que inflige daño al usuario.", "Normal", "120", "100")),
            new ArrayList<>(Arrays.asList("Explosión", "Potente explosión que inflige daño al usuario.", "Normal", "250", "100")),
            new ArrayList<>(Arrays.asList("Foco Energía", "El usuario se concentra, aumentando la probabilidad de golpear críticamente.", "Normal", "0", "0")),
            new ArrayList<>(Arrays.asList("Fortaleza", "Aumenta la Defensa del usuario.", "Normal", "0", "0")),
            new ArrayList<>(Arrays.asList("Fuerza", "Potente golpe físico.", "Normal", "80", "100")),
            new ArrayList<>(Arrays.asList("Furia", "Ataque de rabia que aumenta su potencia con cada golpe recibido.", "Normal", "18 (puede golpear de 2 a 5 veces)", "80")),
            new ArrayList<>(Arrays.asList("Golpe Cabeza", "Golpea al oponente con la cabeza.", "Normal", "70", "100")),
            new ArrayList<>(Arrays.asList("Golpe Cuerpo", "Golpea al oponente con el cuerpo.", "Normal", "85", "100")),
            new ArrayList<>(Arrays.asList("Golpes Furia", "Ataque de golpes rápidos.", "Normal", "15 (puede golpear de 2 a 5 veces)", "85")),
            new ArrayList<>(Arrays.asList("Gruñido", "Gruñido que reduce el Ataque del oponente.", "Normal", "0", "100")),
            new ArrayList<>(Arrays.asList("Guillotina", "Golpe que puede derrotar al oponente de un solo golpe si tiene menos nivel.", "Normal", "0", "30")),
            new ArrayList<>(Arrays.asList("Hipercolmillo", "Mordida poderosa que puede hacer retroceder al oponente.", "Normal", "80", "90")),
            new ArrayList<>(Arrays.asList("Hiperrayo", "Potente rayo de energía que debe recargarse después de su uso.", "Normal", "150", "90")),
            new ArrayList<>(Arrays.asList("Látigo", "Golpea al oponente con una cola o tentáculo.", "Normal", "15 (puede golpear de 2 a 5 veces)", "100")),
            new ArrayList<>(Arrays.asList("Malicioso", "Intimida al oponente, reduciendo su Ataque.", "Siniestro", "0", "100")),
            new ArrayList<>(Arrays.asList("Megapatada", "Potente patada que puede hacer retroceder al oponente.", "Lucha", "120", "75")),
            new ArrayList<>(Arrays.asList("Megapuño", "Puñetazo fuerte que puede hacer retroceder al oponente.", "Lucha", "80", "85")),
            new ArrayList<>(Arrays.asList("Meteoros", "Lanza meteoritos al oponente durante varios turnos.", "Roca", "14 (puede golpear de 2 a 5 veces)", "85")),
            new ArrayList<>(Arrays.asList("Metrónomo", "Usa un movimiento al azar.", "Normal", "0", "0")),
            new ArrayList<>(Arrays.asList("Mimético", "Copia el último movimiento usado por el oponente.", "Normal", "0", "0")),
            new ArrayList<>(Arrays.asList("Ovocuración", "Restaura la mitad de  PS del usuario.", "Normal","-", "-")),
            new ArrayList<>(Arrays.asList("Pantalla de Humo", "Genera una pantalla de humo que reduce la precisión del oponente.", "Veneno", "0", "100")),
            new ArrayList<>(Arrays.asList("Perforador", "Ataca al oponente a través de su defensa.", "Normal", "80", "100")),
            new ArrayList<>(Arrays.asList("Pisotón", "Golpea al oponente con el peso del cuerpo.", "Normal", "60", "100")),
            new ArrayList<>(Arrays.asList("Placaje", "Ataque de carga total.", "Normal", "50", "100")),
            new ArrayList<>(Arrays.asList("Puño Cometa", "Puñetazo cargado que puede hacer retroceder al oponente.", "Normal", "18 (puede golpear de 2 a 5 veces)", "85")),
            new ArrayList<>(Arrays.asList("Puño Mareo", "Puñetazo confuso que puede hacer retroceder al oponente.", "Normal", "60", "100")),
            new ArrayList<>(Arrays.asList("Recuperación", "Restaura la mitad de los PS máximos del usuario.", "Normal", "0", "0")),
            new ArrayList<>(Arrays.asList("Reducción", "Reduce la Velocidad del oponente.", "Normal", "0", "100")),
            new ArrayList<>(Arrays.asList("Remolino", "Remueve los cambios en las estadísticas del usuario.", "Normal", "40", "100")),
            new ArrayList<>(Arrays.asList("Restricción", "Restringe el movimiento del oponente durante varios turnos.", "Normal", "35", "85")),
            new ArrayList<>(Arrays.asList("Rizo Defensa", "Enrolla el cuerpo para aumentar la Defensa.", "Normal", "0", "0")),
            new ArrayList<>(Arrays.asList("Rugido", "Asusta al oponente, reduciendo su Ataque.", "Normal", "0", "100")),
            new ArrayList<>(Arrays.asList("Salpicadura", "Salta alto, pero no tiene ningún efecto.", "Normal", "0", "0")),
            new ArrayList<>(Arrays.asList("Saña", "Ataque furioso que aumenta su potencia con cada golpe recibido.", "Normal", "18 (puede golpear de 2 a 5 veces)", "80")),
            new ArrayList<>(Arrays.asList("Superdiente", "Mordisco poderoso que puede hacer retroceder al oponente.", "Normal", "80", "90")),
            new ArrayList<>(Arrays.asList("Supersónico", "Emite un sonido ultrasónico que puede confundir al oponente.", "Normal", "0", "55")),
            new ArrayList<>(Arrays.asList("Sustituto", "Crea un muñeco que recibe el daño en lugar del usuario.", "Normal", "0", "0")),
            new ArrayList<>(Arrays.asList("Transformación", "Cambia la forma del usuario para copiar al oponente.", "Normal", "0", "0")),
            new ArrayList<>(Arrays.asList("Triataque", "Ataque que puede congelar, quemar o paralizar al oponente.", "Normal", "80", "100")),
            new ArrayList<>(Arrays.asList("Venganza", "Ataque físico que inflige más daño si el usuario ha sufrido antes.", "Lucha", "60", "100")),
            new ArrayList<>(Arrays.asList("Viento Cortante", "Crea vientos cortantes que pueden golpear al oponente incluso en el aire.", "Normal", "60", "95")),
            new ArrayList<>(Arrays.asList("Absorber", "Absorbe la energía vital del oponente, recuperando parte de los PS.", "Planta", "20", "100")),
            new ArrayList<>(Arrays.asList("Danza Pétalo", "Danza que ataca con pétalos afilados.", "Planta", "70", "100")),
            new ArrayList<>(Arrays.asList("Drenadoras", "Planta semillas en el oponente para robarle PS cada turno.", "Planta", "0", "90")),
            new ArrayList<>(Arrays.asList("Espora", "Dispersa esporas que pueden inducir al sueño al oponente.", "Planta", "0", "75")),
            new ArrayList<>(Arrays.asList("Hoja Afilada", "Lanza hojas afiladas como cuchillas.", "Planta", "55", "95")),
            new ArrayList<>(Arrays.asList("Látigo Cepa", "Ataque con látigo de plantas que puede hacer retroceder al oponente.", "Planta", "35", "100")),
            new ArrayList<>(Arrays.asList("Megaagotar", "Absorbe la energía vital del oponente, recuperando parte de los PS.", "Planta", "40", "100")),
            new ArrayList<>(Arrays.asList("Paralizador", "Paraliza al oponente con una descarga eléctrica.", "Planta", "15", "90")),
            new ArrayList<>(Arrays.asList("Rayo Solar", "Carga de energía en el primer turno y ataca en el segundo. No funciona en días nublados.", "Planta", "120", "100")),
            new ArrayList<>(Arrays.asList("Somnífero", "Arroja polvo que induce al sueño al oponente.", "Planta", "0", "75")),
            new ArrayList<>(Arrays.asList("Agilidad", "Aumenta la Velocidad del usuario.", "Psiquico", "0", "0")),
            new ArrayList<>(Arrays.asList("Amnesia", "Aumenta la Defensa Especial del usuario.", "Psiquico", "0", "0")),
            new ArrayList<>(Arrays.asList("Barrera", "Crea una barrera que aumenta la Defensa del usuario.", "Psiquico", "0", "0")),
            new ArrayList<>(Arrays.asList("Comesueños", "Drena los PS del oponente mientras está dormido.", "Psiquico", "100", "100")),
            new ArrayList<>(Arrays.asList("Confusión", "Ataque Psiquico que puede confundir al oponente.", "Psiquico", "50", "100")),
            new ArrayList<>(Arrays.asList("Descanso", "El usuario se duerme durante 2 turnos para recuperar completamente los PS.", "Psiquico", "0", "0")),
            new ArrayList<>(Arrays.asList("Hipnosis", "Hipnotiza al oponente para inducirle al sueño.", "Psiquico", "0", "60")),
            new ArrayList<>(Arrays.asList("Kinético", "Ataque Psiquico que baja la precisión del oponente.", "Psiquico", "0", "80")),
            new ArrayList<>(Arrays.asList("Meditación", "Aumenta el Ataque del usuario.", "Psiquico", "0", "0")),
            new ArrayList<>(Arrays.asList("Pantalla Luz", "Crea una pantalla de luz que reduce el daño de los ataques especiales.", "Psiquico", "0", "0")),
            new ArrayList<>(Arrays.asList("Psicoonda", "Ataque Psiquico que inflige daño variable.", "Psiquico", "90", "100")),
            new ArrayList<>(Arrays.asList("Psicorrayo", "Ataque Psiquico que puede confundir al oponente.", "Psiquico", "65", "100")),
            new ArrayList<>(Arrays.asList("Psíquico", "Poderoso ataque Psiquico que puede reducir la Defensa Especial del oponente.", "Psiquico", "90", "100")),
            new ArrayList<>(Arrays.asList("Reflejo", "Crea un reflejo que reduce el daño de los ataques físicos.", "Psiquico", "0", "0")),
            new ArrayList<>(Arrays.asList("Teletransporte", "Hace que el usuario huya de la batalla.", "Psiquico", "0", "0")),
            new ArrayList<>(Arrays.asList("Avalancha", "Provoca un deslizamiento de rocas que puede hacer retroceder al oponente.", "Roca", "75", "90")),
            new ArrayList<>(Arrays.asList("Lanzarrocas", "Lanza rocas al oponente.", "Roca", "50", "90")),
            new ArrayList<>(Arrays.asList("Mordisco", "Muerde al oponente con mandíbulas afiladas.", "Siniestro", "60", "100")),
            new ArrayList<>(Arrays.asList("Ataque Arena", "Arroja arena al oponente para disminuir su precisión.", "Tierra", "0", "100")),
            new ArrayList<>(Arrays.asList("Excavar", "Cava un agujero para evadir ataques durante un turno y ataca al siguiente.", "Tierra", "80", "100")),
            new ArrayList<>(Arrays.asList("Fisura", "Golpea al oponente con un movimiento de tierra que puede derrotarlo de un solo golpe.", "Tierra", "-", "30")),
            new ArrayList<>(Arrays.asList("Hueso Palo", "Golpea al oponente con un hueso.", "Tierra", "50", "90")),
            new ArrayList<>(Arrays.asList("Huesomerang", "Lanza un hueso que golpea al oponente dos veces.", "Tierra", "50", "90")),
            new ArrayList<>(Arrays.asList("Terremoto", "Saca al oponente del suelo con una fuerte sacudida.", "Tierra", "100", "100")),
            new ArrayList<>(Arrays.asList("Ácido", "Ataque de tipo veneno que puede reducir la Defensa Especial del oponente.", "Veneno", "40", "100")),
            new ArrayList<>(Arrays.asList("Armadura Ácida", "Recubre al usuario con una capa ácida que aumenta su Defensa.", "Veneno", "0", "0")),
            new ArrayList<>(Arrays.asList("Gas Venenoso", "Arroja gas venenoso que envenena al oponente.", "Veneno", "0", "90")),
            new ArrayList<>(Arrays.asList("Picotazo Veneno", "Ataque de picotazo que puede envenenar al oponente.", "Veneno", "35", "100")),
            new ArrayList<>(Arrays.asList("Polución", "Crea una nube de contaminación que puede envenenar al oponente.", "Veneno", "65", "100")),
            new ArrayList<>(Arrays.asList("Polvo Veneno", "Arroja polvo venenoso que envenena al oponente.", "Veneno", "0", "75")),
            new ArrayList<>(Arrays.asList("Residuos", "Ataque de tipo veneno que puede envenenar al oponente.", "Veneno", "20", "80")),
            new ArrayList<>(Arrays.asList("Tóxico", "Envenena al oponente de forma severa.", "Veneno", "-", "85")),
            new ArrayList<>(Arrays.asList("Ataque Aéreo", "Ataque de vuelo que puede golpear al oponente incluso en el aire.", "Volador", "60", "95")),
            new ArrayList<>(Arrays.asList("Ataque Ala", "Ataque con alas que puede aumentar la velocidad del usuario.", "Volador", "60", "100")),
            new ArrayList<>(Arrays.asList("Movimiento Espejo", "Copia el último movimiento usado por el oponente.", "Normal", "-", "-")),
            new ArrayList<>(Arrays.asList("Pico Taladro", "Gira con el pico como taladro para golpear al oponente.", "Volador", "80", "100")),
            new ArrayList<>(Arrays.asList("Picotazo", "Picotazo rápido que puede hacer retroceder al oponente.", "Normal", "35", "100")),
            new ArrayList<>(Arrays.asList("Tornado", "Genera un tornado que puede hacer retroceder al oponente.", "Volador", "40", "100")),
            new ArrayList<>(Arrays.asList("Vuelo", "Se eleva en el aire en el primer turno y ataca en el segundo. Aumenta la evasión durante el primer turno.", "Volador", "90", "90")),
            new ArrayList<>(Arrays.asList("Portazo", "Un fuerte portazo que puede hacer retroceder al oponente.", "Normal", "70", "100")),
            new ArrayList<>(Arrays.asList("Rapidez", "Un movimiento rápido que aumenta la velocidad del usuario.", "Psiquico", "-", "-")),
            new ArrayList<>(Arrays.asList("Golpe", "Un golpe rápido que puede aumentar la probabilidad de un golpe crítico.", "Normal", "50", "100")),
            new ArrayList<>(Arrays.asList("Contador", "Un movimiento de contraataque que devuelve el doble de daño recibido.", "Lucha", "-", "-")),
            new ArrayList<>(Arrays.asList("Repetición", "Un movimiento que puede golpear al oponente repetidamente.", "Normal", "20", "80"))
    ));

    public static ArrayList<ArrayList<String>> getObjetos() {
        return objetos_datos;
    }

    public static ArrayList<ArrayList<String>> getPokemon_datos() {
        return pokemon_datos;
    }

    public static ArrayList<ArrayList<String>> getMovimientos() {
        return movimientos;
    }

    public static String getNiveles_pokemon() {
        return niveles_pokemon;
    }

    public static String getMovimientos_pokemon() {
        return movimientos_pokemon;
    }

    public static ArrayList<String> devolverPokemons() {
        return pokemons;
    }
}
