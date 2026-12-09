package dk.superawesome.factorio.util.statics;

import org.bukkit.util.BlockVector;

/**
 * A {@link BlockVector} with a well distributed hash code.
 * <p>
 * Bukkit's {@code BlockVector.hashCode()} is {@code (x >> 13) ^ (y >> 7) ^ z}, which for normal
 * coordinates collapses to just {@code z}. Used as a hash map key, every block with the same z
 * lands in the same bucket, turning lookups into linear scans. Always use this class (through
 * {@link BlockUtil#getVec} or {@link #of}) for vectors used as map or set keys.
 */
public final class HashedBlockVector extends BlockVector {

    public HashedBlockVector(int x, int y, int z) {
        super(x, y, z);
    }

    public static BlockVector of(BlockVector vec) {
        if (vec instanceof HashedBlockVector) {
            return vec;
        }
        return new HashedBlockVector(vec.getBlockX(), vec.getBlockY(), vec.getBlockZ());
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof BlockVector other)) {
            return false;
        }
        return getBlockX() == other.getBlockX()
                && getBlockY() == other.getBlockY()
                && getBlockZ() == other.getBlockZ();
    }

    @Override
    public int hashCode() {
        return getBlockX() * 73856093 ^ getBlockY() * 19349663 ^ getBlockZ() * 83492791;
    }

    @Override
    public HashedBlockVector clone() {
        return (HashedBlockVector) super.clone();
    }
}
