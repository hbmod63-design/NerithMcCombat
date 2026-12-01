private void startSpawnTeleport(Player player) {
    if (spawn == null) {
        player.sendMessage(color("&cSpawn is not set."));
        return;
    }
    UUID id = player.getUniqueId();
    cancelTeleport(id, false);

    teleportStart.put(id, player.getLocation().clone());

    BukkitTask task = new BukkitRunnable() {
        int seconds = 5;

        @Override
        public void run() {
            if (!player.isOnline()) {
                cancelTeleport(id, false);
                return;
            }
            if (seconds <= 0) {
                Location target = getSpawn();
                cancelTeleport(id, false);
                if (target != null) player.teleportAsync(target);
                return;
            }
            player.sendActionBar(color("&aTeleport in &f" + seconds + " &7don't move"));
            seconds--;
        }
    }.runTaskTimer(this, 0L, 20L);

    teleporting.put(id, task);
}
