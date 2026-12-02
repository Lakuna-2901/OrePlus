package com.gmail.jaquadro.oreplus;

import org.bukkit.block.Biome;
import org.bukkit.configuration.ConfigurationSection;
import org.bukkit.configuration.MemoryConfiguration;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;

public class ClearRule
{
    private boolean _enabled;
    private OPMaterial _material;
    private OPMaterial _clearMaterial;
    private int _minHeight;
    private int _maxHeight;

    private List<Biome> _includedBiomes;

    public ClearRule (ConfigurationSection config) {
        _material = new OPMaterial(config.getString("block", ""));
        _clearMaterial = new OPMaterial(config.getString("replacement", ""));

        _enabled = config.getBoolean("enabled", true);
        _minHeight = config.getInt("min-height", 0);
        _maxHeight = config.getInt("max-height", 64);

        _includedBiomes = processBiomeList(config.getStringList("biomes"));
    }

    @SuppressWarnings("unchecked")
    public static List<ClearRule> LoadFromList (List<Map<?, ?>> configList) {
        List<ClearRule> result = new ArrayList<ClearRule>();
        if (configList == null)
            return result;

        for (Map<?, ?> item : configList) {
            Map<String, Object> castItem = (Map<String, Object>)item;

            MemoryConfiguration config = new MemoryConfiguration();
            config.addDefaults(castItem);
            result.add(new ClearRule(config.getDefaults()));
        }

        return result;
    }

    public static List<ClearRule> LoadFromWorldConfig (ConfigurationSection worldConfig) {
        if (!worldConfig.contains("clear"))
            return new ArrayList<ClearRule>();
        else
            return LoadFromList(worldConfig.getMapList("clear"));
    }

    public boolean isEnabled() {
        return _enabled;
    }

    public OPMaterial getMaterial () {
        return _material;
    }

    public OPMaterial getClearMaterial () {
        return _clearMaterial;
    }

    public int getMinHeight () {
        return _minHeight;
    }

    public int getMaxHeight () {
        return _maxHeight;
    }

    public List<Biome> getIncludedBiomes () {
        return _includedBiomes;
    }


    // Pre-1.18 biome names renamed in 1.18; map them so old configs keep working.
    private static final java.util.Map<String, String> LEGACY_BIOMES = new java.util.HashMap<String, String>();
    static {
        LEGACY_BIOMES.put("EXTREME_HILLS", "WINDSWEPT_HILLS");
        LEGACY_BIOMES.put("EXTREME_HILLS_EDGE", "WINDSWEPT_FOREST");
        LEGACY_BIOMES.put("EXTREME_HILLS_MOUNTAINS", "WINDSWEPT_HILLS");
        LEGACY_BIOMES.put("EXTREME_HILLS_PLUS_TREES", "WINDSWEPT_FOREST");
        LEGACY_BIOMES.put("JUNGLE_HILLS", "SPARSE_JUNGLE");
        LEGACY_BIOMES.put("JUNGLE_EDGE", "SPARSE_JUNGLE");
        LEGACY_BIOMES.put("JUNGLE_EDGE_MOUNTAINS", "SPARSE_JUNGLE");
        LEGACY_BIOMES.put("DESERT_HILLS", "DESERT");
        LEGACY_BIOMES.put("FOREST_HILLS", "FOREST");
        LEGACY_BIOMES.put("TAIGA_HILLS", "TAIGA");
        LEGACY_BIOMES.put("TAIGA_MOUNTAINS", "TAIGA");
        LEGACY_BIOMES.put("COLD_TAIGA_HILLS", "OLD_GROWTH_SPRUCE_TAIGA");
        LEGACY_BIOMES.put("COLD_TAIGA_MOUNTAINS", "OLD_GROWTH_SPRUCE_TAIGA");
        LEGACY_BIOMES.put("MEGA_TAIGA_HILLS", "OLD_GROWTH_SPRUCE_TAIGA");
        LEGACY_BIOMES.put("REDWOOD_TAIGA_HILLS_MOUNTAINS", "OLD_GROWTH_PINE_TAIGA");
        LEGACY_BIOMES.put("MESA", "BADLANDS");
        LEGACY_BIOMES.put("MESA_PLATEAU", "BADLANDS_PLATEAU");
        LEGACY_BIOMES.put("MESA_PLATEAU_F", "WOODEN_BADLANDS_PLATEAU");
        LEGACY_BIOMES.put("MESA_PLATEAU_F_MOUNTAINS", "WOODEN_BADLANDS_PLATEAU");
        LEGACY_BIOMES.put("MESA_PLATEAU_MOUNTAINS", "BADLANDS_PLATEAU");
        LEGACY_BIOMES.put("MESA_BRYCE", "ERODED_BADLANDS");
        LEGACY_BIOMES.put("SAVANNA_MOUNTAINS", "WINDSWEPT_SAVANNA");
        LEGACY_BIOMES.put("SAVANNA_PLATEAU_MOUNTAINS", "WINDSWEPT_SAVANNA");
        LEGACY_BIOMES.put("SWAMPLAND", "SWAMP");
        LEGACY_BIOMES.put("SWAMPLAND_MOUNTAINS", "SWAMP");
        LEGACY_BIOMES.put("ICE_PLAINS", "SNOWY_PLAINS");
        LEGACY_BIOMES.put("ICE_MOUNTAINS", "SNOWY_PLAINS");
        LEGACY_BIOMES.put("ICE_PLAINS_SPIKES", "ICE_SPIKES");
        LEGACY_BIOMES.put("MUSHROOM_ISLAND_SHORE", "MUSHROOM_FIELDS");
        LEGACY_BIOMES.put("BEACHES", "BEACH");
        LEGACY_BIOMES.put("STONE_SHORE", "STONY_SHORE");
    }

    private static Biome parseBiome (String name) {
        String upper = name.toUpperCase();
        try {
            return Biome.valueOf(upper);
        } catch (Exception e) { }
        String mapped = LEGACY_BIOMES.get(upper);
        if (mapped != null) {
            try {
                return Biome.valueOf(mapped);
            } catch (Exception e) { }
        }
        return null;
    }

    private static List<Biome> processBiomeList (List<String> biomes) {
        List<Biome> result = new ArrayList<Biome>();
        if (biomes == null)
            return result;

        for (String name : biomes) {
            Biome biome = parseBiome(name);
            if (biome != null)
                result.add(biome);
        }

        return result;
    }
}
