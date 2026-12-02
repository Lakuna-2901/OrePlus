package com.gmail.jaquadro.oreplus;

import org.bukkit.Material;

/**
 * A block material parsed from config. Upstream (2013) stored legacy numeric
 * block IDs (Material.getId()), which were removed in the 1.13 flattening.
 * This port stores the Material enum directly instead.
 *
 * Accepted forms: "IRON_ORE" (case-insensitive). A ":data" suffix is
 * accepted but ignored (data values no longer exist post-flattening).
 * Bare numbers are no longer valid and produce an invalid material.
 */
public class OPMaterial
{
    private boolean _blockValid = true;
    private Material _material;

    public OPMaterial (String str) {
        if (str == null) {
            _blockValid = false;
            return;
        }

        String name = str.trim();
        // Strip a legacy ":data" suffix; data values are meaningless now.
        int colon = name.indexOf(':');
        if (colon >= 0)
            name = name.substring(0, colon);

        try {
            _material = Material.valueOf(name.toUpperCase());
            return;
        }
        catch (Exception e) { }

        _blockValid = false;
    }

    public OPMaterial (Material material) {
        _material = material;
    }

    public boolean isBlockValid () {
        return _blockValid;
    }

    /** Data values no longer exist; always false in this port. */
    public boolean isDataValid() {
        return false;
    }

    public Material getMaterial () {
        return _material;
    }
}
