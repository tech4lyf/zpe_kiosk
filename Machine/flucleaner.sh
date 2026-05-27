#!/bin/bash

# Define the command you want to execute
command_to_execute="flutter clean"

# Path to the directory containing the folders where you want to execute the command
directory_path="/Users/iamakashrajasingh/StudioProjects/ZPe/Machine"

# Check if the specified path exists
if [ -d "$directory_path" ]; then
    # Loop through each directory in the specified path
    for dir in "$directory_path"/*; do
        if [ -d "$dir" ]; then  # Check if it's a directory
            echo "Executing command in $dir"
            # Run the command in each directory
            (cd "$dir" && eval "$command_to_execute")
        fi
    done
else
    echo "Directory not found: $directory_path"
fi

