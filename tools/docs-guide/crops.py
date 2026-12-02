"""Cuts the full grabs (1280x800, GUI scale 2) into the pictures the docs use.
  python3 tools/docs-guide/crops.py RAW_FOLDER
RAW_FOLDER holds the full grabs named as in SHOTS.md; the results go to docs/.gitbook/assets/."""
import os, sys
from PIL import Image

DIALOG = (200, 0, 1080, 800)
CHAT = 680
CROPS = {
    # name: (raw grab, box or None for the whole picture)
    'setup-reminder.png': ('01-join', (0, 664, CHAT, 722)),
    'tour-reset-on-refresh.png': ('02-step1', DIALOG),
    'tour-approval.png': ('03-step2', DIALOG),
    'tour-refresh.png': ('04-step3', DIALOG),
    'tour-protection.png': ('07-step6', DIALOG),
    'tour-finish.png': ('12-finish', DIALOG),
    'discovery-message.png': ('13-discovered', (0, 678, CHAT, 724)),
    'command-list.png': ('14-list', (0, 680, CHAT, 722)),
    'command-info.png': ('15-info', (0, 608, CHAT, 722)),
    'command-approve.png': ('16-approve', (0, 656, CHAT, 722)),
    'player-chest.png': ('18-chest', (240, 60, 1040, 560)),
    'player-loot.png': ('19-loot', (460, 230, 820, 570)),
    'player-protected.png': ('21-protected', (160, 0, 1120, 800)),
    'player-banned.png': ('22-banned', (0, 694, CHAT, 722)),
    'menu-cities.png': ('23-menu-list', (450, 160, 880, 600)),
    'menu-city.png': ('24-menu-city', (450, 160, 900, 600)),
    'menu-restore.png': ('25-menu-restore', (450, 160, 1210, 600)),
    'menu-players.png': ('26-menu-players', (450, 160, 1220, 520)),
    'menu-player-chests.png': ('27-menu-player-chests', (450, 160, 830, 520)),
    'menu-compare.png': ('28-menu-compare', (450, 180, 920, 560)),
    'menu-chests.png': ('29-menu-chests', (450, 160, 830, 520)),
    'menu-chest-loot.png': ('30-menu-chest-loot', (450, 225, 830, 600)),
    'loot-template.png': ('31-template', (0, 220, 840, 720)),
    'command-check.png': ('32-check', (0, 606, CHAT, 722)),
    'command-bans.png': ('33-bans', (0, 682, CHAT, 722)),
    'command-snapshot.png': ('34-snapshot', (0, 698, CHAT, 722)),
    'griefed.png': ('35-griefed', None),
    'command-reset.png': ('36-reset-chat', (0, 700, CHAT, 722)),
    'restored.png': ('37-restored', None),
    'hero-city.png': ('38-hero', None),
    'menu-refresh.png': ('39-menu-refresh', (450, 160, 1095, 480)),
    'command-refreshed.png': ('40-refreshed', (0, 696, CHAT, 722)),
}

raw = sys.argv[1]
out = os.path.join(os.path.dirname(__file__), '..', '..', 'docs', '.gitbook', 'assets')
os.makedirs(out, exist_ok=True)
for name, (src, box) in CROPS.items():
    im = Image.open(os.path.join(raw, src + '.png')).convert('RGB')
    (im.crop(box) if box else im).save(os.path.join(out, name))
    print(name)
