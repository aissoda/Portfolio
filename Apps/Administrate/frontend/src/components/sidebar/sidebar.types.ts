import type {LucideIcon} from "lucide-react";

export type  SidebarItem = {
    label:string;
    icon: LucideIcon,
    href:string;
    description?: string;
};

export type SidebarSection = {
    label?: string;
    shortLabel?: string;
    items: SidebarItem[];
}